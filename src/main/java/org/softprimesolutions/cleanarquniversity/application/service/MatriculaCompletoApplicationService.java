package org.softprimesolutions.cleanarquniversity.application.service;

import org.softprimesolutions.cleanarquniversity.application.dto.command.*;
import org.softprimesolutions.cleanarquniversity.application.dto.response.MatriculaResponse;
import org.softprimesolutions.cleanarquniversity.application.mapper.MatriculaMapper;
import org.softprimesolutions.cleanarquniversity.domain.entity.*;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.exception.EntityNotFoundException;
import org.softprimesolutions.cleanarquniversity.domain.exception.SeccionSinCapacidadException;
import org.softprimesolutions.cleanarquniversity.domain.repository.*;
import org.softprimesolutions.cleanarquniversity.domain.service.MatriculaValidationService;
import org.softprimesolutions.cleanarquniversity.domain.service.PagoValidationService;
import org.softprimesolutions.cleanarquniversity.domain.service.CalificacionValidationService;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Dinero;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Application Service completo para Matrícula
 *
 * Orquesta todos los procesos relacionados con matrículas, pagos y calificaciones
 * Usa los Domain Services para validaciones complejas
 */
@Service
@Transactional
public class MatriculaCompletoApplicationService {

    private final MatriculaRepository matriculaRepository;
    private final EstudianteRepository estudianteRepository;
    private final SeccionRepository seccionRepository;
    private final MatriculaValidationService matriculaValidationService;
    private final PagoValidationService pagoValidationService;
    private final CalificacionValidationService calificacionValidationService;
    private final MatriculaApplicationService matriculaApplicationService;

    public MatriculaCompletoApplicationService(
            MatriculaRepository matriculaRepository,
            EstudianteRepository estudianteRepository,
            SeccionRepository seccionRepository,
            MatriculaValidationService matriculaValidationService,
            PagoValidationService pagoValidationService,
            CalificacionValidationService calificacionValidationService,
            MatriculaApplicationService matriculaApplicationService) {
        this.matriculaRepository = matriculaRepository;
        this.estudianteRepository = estudianteRepository;
        this.seccionRepository = seccionRepository;
        this.matriculaValidationService = matriculaValidationService;
        this.pagoValidationService = pagoValidationService;
        this.calificacionValidationService = calificacionValidationService;
        this.matriculaApplicationService = matriculaApplicationService;
    }

    /**
     * Crear una nueva matrícula con todas las validaciones
     */
    public MatriculaResponse crearMatricula(CrearMatriculaCommand command) {
        // Buscar estudiante
        Estudiante estudiante = estudianteRepository.buscarPorId(command.getEstudianteId())
                .orElseThrow(() -> new EntityNotFoundException("Estudiante", command.getEstudianteId()));

        if (!estudiante.isActivo()) {
            throw new BusinessRuleException("El estudiante no está activo");
        }

        // Buscar sección
        Seccion seccion = seccionRepository.buscarPorId(command.getSeccionId())
                .orElseThrow(() -> new EntityNotFoundException("Seccion", command.getSeccionId()));

        if (!seccion.isActivo()) {
            throw new BusinessRuleException("La sección no está activa");
        }

        // Validar que hay cupos disponibles
        if (!seccion.tieneCapacidadDisponible()) {
            throw new SeccionSinCapacidadException("La sección no tiene cupos disponibles");
        }

        // Validar que no esté ya matriculado en esta sección
        if (matriculaRepository.existeMatricula(command.getEstudianteId(), command.getSeccionId())) {
            throw new BusinessRuleException(
                    "El estudiante ya está matriculado en esta sección"
            );
        }

        // Validar prerequisitos usando Domain Service
        matriculaValidationService.validarPrerequisitos(estudiante, seccion);

        // Validar límite de créditos usando Domain Service
        matriculaValidationService.validarLimiteCreditos(estudiante, seccion);

        // Crear matrícula
        Dinero costo = new Dinero(command.getCosto());
        Matricula matricula = Matricula.crear(
                command.getEstudianteId(),
                command.getSeccionId(),
                costo
        );

        // Incrementar contador de matriculados en la sección
        seccion.incrementarMatriculados();
        seccionRepository.guardar(seccion);

        // Persistir matrícula y publicar eventos (delegamos en MatriculaApplicationService)
        // Este método hace el save y publica los eventos a RabbitMQ y Kafka
        MatriculaResponse response = matriculaApplicationService.crearMatricula(matricula);

        return response;
    }

    /**
     * Registrar pago en una matrícula
     */
    public MatriculaResponse registrarPago(RegistrarPagoCommand command) {
        Matricula matricula = matriculaRepository.buscarPorId(command.getMatriculaId())
                .orElseThrow(() -> new EntityNotFoundException("Matricula", command.getMatriculaId()));

        // Crear Dinero
        Dinero montoPago = new Dinero(command.getMonto());

        // Validar monto del pago usando Domain Service
        pagoValidationService.validarMontoPago(matricula, montoPago);

        // Registrar pago
        Pago pago = matricula.registrarPago(montoPago, command.getMetodoPago());

        if (command.getReferencia() != null) {
            pago.agregarReferencia(command.getReferencia());
        }

        // Persistir
        matricula = matriculaRepository.guardar(matricula);

        return MatriculaMapper.toResponse(matricula);
    }

    /**
     * Solicitar fraccionamiento de pago
     */
    public MatriculaResponse solicitarFraccionamiento(
            SolicitarFraccionamientoPagoCommand command) {

        Matricula matricula = matriculaRepository.buscarPorId(command.getMatriculaId())
                .orElseThrow(() -> new EntityNotFoundException("Matricula", command.getMatriculaId()));

        // Validar fraccionamiento usando Domain Service
        pagoValidationService.validarFraccionamientoPago(matricula, command.getNumeroCuotas());

        // TODO: Aquí se crearía un plan de fraccionamiento
        // Por ahora solo validamos

        return MatriculaMapper.toResponse(matricula);
    }

    /**
     * Aplicar descuento a una matrícula
     */
    public MatriculaResponse aplicarDescuento(AplicarDescuentoCommand command) {
        Matricula matricula = matriculaRepository.buscarPorId(command.getMatriculaId())
                .orElseThrow(() -> new EntityNotFoundException("Matricula", command.getMatriculaId()));

        // Validar descuento usando Domain Service
        pagoValidationService.validarDescuento(
                matricula,
                command.getValor(),
                command.getTipo().toString()
        );

        // Calcular nuevo costo basado en el tipo de valor
        BigDecimal nuevoMonto;
        if (command.getTipoValor() == AplicarDescuentoCommand.TipoValor.PORCENTAJE) {
            BigDecimal porcentaje = BigDecimal.ONE.subtract(
                    command.getValor().divide(new BigDecimal("100"))
            );
            nuevoMonto = matricula.getCosto().getMonto().multiply(porcentaje);
        } else {
            // MONTO_FIJO: restar el valor directamente
            nuevoMonto = matricula.getCosto().getMonto().subtract(command.getValor());
        }

        // TODO: Aquí se actualizaría el costo de la matrícula
        // Necesitaríamos agregar un método en el dominio para esto como:
        // matricula.aplicarDescuento(new Dinero(nuevoMonto));

        return MatriculaMapper.toResponse(matricula);
    }

    /**
     * Registrar calificación
     */
    public MatriculaResponse registrarCalificacion(RegistrarCalificacionCommand command) {
        Matricula matricula = matriculaRepository.buscarPorId(command.getMatriculaId())
                .orElseThrow(() -> new EntityNotFoundException("Matricula", command.getMatriculaId()));

        // Validar registro de calificación usando Domain Service
        calificacionValidationService.validarRegistroCalificacion(matricula);

        // Crear calificación
        Calificacion calificacion = matricula.crearCalificacion();
        calificacion.registrarNota(command.getNota());

        if (command.getObservacion() != null) {
            calificacion.agregarObservacion(command.getObservacion());
        }

        // Persistir
        matricula = matriculaRepository.guardar(matricula);

        return MatriculaMapper.toResponse(matricula);
    }

    /**
     * Actualizar calificación
     */
    public MatriculaResponse actualizarCalificacion(ActualizarCalificacionCommand command) {
        // TODO: Necesitamos buscar la matrícula que tiene esta calificación
        // Por ahora se asume que tenemos acceso a la calificación directamente
        // En una implementación completa, necesitaríamos un CalificacionRepository

        // Temporal: Este método necesita refactorización para buscar por calificacionId
        throw new UnsupportedOperationException(
                "Este método necesita ser implementado con CalificacionRepository. " +
                "Command usa calificacionId=" + command.getCalificacionId()
        );
    }

    /**
     * Solicitar revisión de calificación
     */
    public void solicitarRevisionCalificacion(SolicitarRevisionCalificacionCommand command) {
        // TODO: Necesitamos buscar la matrícula que tiene esta calificación
        // Command usa calificacionId, no matriculaId
        // En una implementación completa, necesitaríamos un CalificacionRepository

        throw new UnsupportedOperationException(
                "Este método necesita ser implementado con CalificacionRepository. " +
                "Command usa calificacionId=" + command.getCalificacionId()
        );
    }

    /**
     * Completar matrícula
     */
    public MatriculaResponse completarMatricula(Long matriculaId) {
        Matricula matricula = matriculaRepository.buscarPorId(matriculaId)
                .orElseThrow(() -> new EntityNotFoundException("Matricula", matriculaId));

        // Completar (el dominio valida que esté pagada y tenga calificación)
        matricula.completar();

        matricula = matriculaRepository.guardar(matricula);

        return MatriculaMapper.toResponse(matricula);
    }

    /**
     * Anular matrícula
     */
    public void anularMatricula(AnularMatriculaCommand command) {
        Matricula matricula = matriculaRepository.buscarPorId(command.getMatriculaId())
                .orElseThrow(() -> new EntityNotFoundException("Matricula", command.getMatriculaId()));

        // Anular
        matricula.anular();

        // Liberar cupo en la sección
        Seccion seccion = seccionRepository.buscarPorId(matricula.getSeccionId())
                .orElseThrow(() -> new EntityNotFoundException("Seccion", matricula.getSeccionId()));

        seccion.decrementarMatriculados();
        seccionRepository.guardar(seccion);

        // Persistir
        matriculaRepository.guardar(matricula);
    }

    /**
     * Rectificar matrícula (cambiar de sección)
     */
    public MatriculaResponse rectificarMatricula(RectificarMatriculaCommand command) {
        Matricula matriculaAntigua = matriculaRepository.buscarPorId(command.getMatriculaActualId())
                .orElseThrow(() -> new EntityNotFoundException("Matricula", command.getMatriculaActualId()));

        // Validar que no esté completada
        if (matriculaAntigua.getEstado() == Matricula.EstadoMatricula.COMPLETADO) {
            throw new BusinessRuleException(
                    "No se puede rectificar una matrícula completada"
            );
        }

        // Buscar nueva sección
        Seccion nuevaSeccion = seccionRepository.buscarPorId(command.getNuevaSeccionId())
                .orElseThrow(() -> new EntityNotFoundException("Seccion", command.getNuevaSeccionId()));

        if (!nuevaSeccion.tieneCapacidadDisponible()) {
            throw new SeccionSinCapacidadException("La nueva sección no tiene cupos disponibles");
        }

        // Anular matrícula antigua
        matriculaAntigua.anular();

        // Liberar cupo en sección antigua
        Seccion seccionAntigua = seccionRepository.buscarPorId(matriculaAntigua.getSeccionId())
                .orElseThrow(() -> new EntityNotFoundException("Seccion", matriculaAntigua.getSeccionId()));
        seccionAntigua.decrementarMatriculados();

        // Crear nueva matrícula
        Matricula nuevaMatricula = Matricula.crear(
                matriculaAntigua.getEstudianteId(),
                command.getNuevaSeccionId(),
                matriculaAntigua.getCosto()
        );

        // Ocupar cupo en nueva sección
        nuevaSeccion.incrementarMatriculados();

        // Persistir cambios
        matriculaRepository.guardar(matriculaAntigua);
        seccionRepository.guardar(seccionAntigua);
        seccionRepository.guardar(nuevaSeccion);
        nuevaMatricula = matriculaRepository.guardar(nuevaMatricula);

        return MatriculaMapper.toResponse(nuevaMatricula);
    }

    /**
     * Retirarse de un curso
     */
    public void retirarseDeCurso(RetirarseDeCursoCommand command) {
        Matricula matricula = matriculaRepository.buscarPorId(command.getMatriculaId())
                .orElseThrow(() -> new EntityNotFoundException("Matricula", command.getMatriculaId()));

        // Validar fecha límite de retiro (por ejemplo, antes del 50% del periodo)
        // TODO: Implementar lógica de fecha límite

        // Anular matrícula
        matricula.anular();

        // Liberar cupo
        Seccion seccion = seccionRepository.buscarPorId(matricula.getSeccionId())
                .orElseThrow(() -> new EntityNotFoundException("Seccion", matricula.getSeccionId()));

        seccion.decrementarMatriculados();

        // Persistir
        seccionRepository.guardar(seccion);
        matriculaRepository.guardar(matricula);
    }

    /**
     * Buscar matrícula por ID
     */
    @Transactional(readOnly = true)
    public MatriculaResponse buscarPorId(Long matriculaId) {
        Matricula matricula = matriculaRepository.buscarPorId(matriculaId)
                .orElseThrow(() -> new EntityNotFoundException("Matricula", matriculaId));

        return MatriculaMapper.toResponse(matricula);
    }

    /**
     * Listar matrículas de un estudiante
     */
    @Transactional(readOnly = true)
    public List<MatriculaResponse> listarPorEstudiante(Long estudianteId) {
        return matriculaRepository.buscarPorEstudianteId(estudianteId)
                .stream()
                .map(MatriculaMapper::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Listar matrículas de una sección
     */
    @Transactional(readOnly = true)
    public List<MatriculaResponse> listarPorSeccion(Long seccionId) {
        return matriculaRepository.buscarPorSeccionId(seccionId)
                .stream()
                .map(MatriculaMapper::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Calcular promedio ponderado de un estudiante
     */
    @Transactional(readOnly = true)
    public BigDecimal calcularPromedioPonderado(Long estudianteId) {
        return calificacionValidationService.calcularPromedioPonderado(estudianteId);
    }

    /**
     * Verificar si un estudiante está en riesgo académico
     */
    @Transactional(readOnly = true)
    public boolean estaEnRiesgoAcademico(Long estudianteId) {
        BigDecimal promedio = calcularPromedioPonderado(estudianteId);
        return calificacionValidationService.estaEnRiesgoAcademico(promedio);
    }
}

