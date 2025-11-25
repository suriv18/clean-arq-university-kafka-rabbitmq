package org.softprimesolutions.cleanarquniversity.application.service;

import org.softprimesolutions.cleanarquniversity.application.dto.command.ActualizarContactoEstudianteCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearEstudianteCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.ReincorporarEstudianteCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.query.BuscarEstudianteQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.query.CalcularPromedioQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.query.ConsultarHistorialAcademicoQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.query.ListarEstudiantesRiesgoQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.response.EstudianteResponse;
import org.softprimesolutions.cleanarquniversity.application.dto.response.HistorialAcademicoResponse;
import org.softprimesolutions.cleanarquniversity.application.mapper.EstudianteMapper;
import org.softprimesolutions.cleanarquniversity.application.port.in.ActualizarContactoEstudianteUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarEstudiantePorIdUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarEstudiantesUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.CalcularPromedioUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.ConsultarHistorialAcademicoUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.CrearEstudianteUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.ListarEstudiantesActivosUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.ListarEstudiantesRiesgoUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.ReincorporarEstudianteUseCase;
import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;
import org.softprimesolutions.cleanarquniversity.domain.entity.event.EstudianteRegistradoEvent;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.exception.EntityNotFoundException;
import org.softprimesolutions.cleanarquniversity.domain.repository.EstudianteRepository;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Telefono;
import org.softprimesolutions.cleanarquniversity.shared.event.DomainEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Application Service para gestión de estudiantes
 */
@Service
@Transactional
public class EstudianteApplicationService implements
        CrearEstudianteUseCase,
        BuscarEstudiantePorIdUseCase,
        ListarEstudiantesActivosUseCase,
        ActualizarContactoEstudianteUseCase,
        ReincorporarEstudianteUseCase,
        BuscarEstudiantesUseCase,
        ConsultarHistorialAcademicoUseCase,
        ListarEstudiantesRiesgoUseCase,
        CalcularPromedioUseCase {

    private final EstudianteRepository estudianteRepository;
    private final DomainEventPublisher eventPublisher;

    public EstudianteApplicationService(
            EstudianteRepository estudianteRepository,
            DomainEventPublisher eventPublisher) {
        this.estudianteRepository = estudianteRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Estudiante ejecutar(CrearEstudianteCommand command) {
        DocumentoIdentidad documento = new DocumentoIdentidad(
                command.getTipoDocumento(),
                command.getNumeroDocumento()
        );

        Email email = new Email(command.getEmail());

        if (estudianteRepository.existePorDocumentoIdentidad(documento)) {
            throw new BusinessRuleException(
                    "Ya existe un estudiante con el documento: " + documento.getNumero()
            );
        }

        if (estudianteRepository.existePorEmail(email)) {
            throw new BusinessRuleException(
                    "Ya existe un estudiante con el email: " + email.getValue()
            );
        }

        Estudiante estudiante = Estudiante.crear(
                command.getNombre(),
                command.getApellido(),
                documento,
                email,
                command.getFechaNacimiento()
        );

        if (command.getTelefono() != null || command.getDireccion() != null) {
            Telefono telefono = command.getTelefono() != null
                    ? new Telefono(command.getTelefono())
                    : null;

            estudiante.actualizarInformacionContacto(
                    email,
                    telefono,
                    command.getDireccion()
            );
        }

        Estudiante estudianteGuardado = estudianteRepository.guardar(estudiante);

        // Crear y publicar evento de dominio
        EstudianteRegistradoEvent event = new EstudianteRegistradoEvent(
                estudianteGuardado.getId(),
                estudianteGuardado.getNombre(),
                estudianteGuardado.getApellido(),
                estudianteGuardado.getEmail().getValue(),
                estudianteGuardado.getDocumentoIdentidad().getNumero()
        );
        eventPublisher.publish(event);

        // TODO: En el futuro, integrar con RabbitMQ y Kafka para notificaciones y auditoría
        // por ahora solo usamos el DomainEventPublisher interno

        return estudianteGuardado;
    }

    @Override
    public Estudiante ejecutar(Long id) {
        return estudianteRepository.buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Estudiante no encontrado con ID: " + id
                ));
    }

    @Override
    public List<Estudiante> ejecutar() {
        return estudianteRepository.listarActivos();
    }

    @Override
    public void ejecutar(ActualizarContactoEstudianteCommand command) {
        Estudiante estudiante = ejecutar(command.getEstudianteId());

        Email nuevoEmail = command.getEmail() != null ? new Email(command.getEmail()) : null;
        Telefono nuevoTelefono = command.getTelefono() != null ? new Telefono(command.getTelefono()) : null;

        if (nuevoEmail != null && !nuevoEmail.equals(estudiante.getEmail())) {
            if (estudianteRepository.existePorEmail(nuevoEmail)) {
                throw new BusinessRuleException(
                        "El email " + nuevoEmail.getValue() + " ya está en uso por otro estudiante"
                );
            }
        }

        estudiante.actualizarInformacionContacto(
                nuevoEmail != null ? nuevoEmail : estudiante.getEmail(),
                nuevoTelefono,
                command.getDireccion()
        );

        estudianteRepository.guardar(estudiante);

        // TODO: En el futuro, publicar evento de actualización de contacto a Kafka para auditoría
    }

    @Override
    public void ejecutar(ReincorporarEstudianteCommand command) {
        Estudiante estudiante = ejecutar(command.getEstudianteId());

        if (estudiante.isActivo()) {
            throw new BusinessRuleException(
                    "El estudiante ya está activo, no requiere reincorporación"
            );
        }

        estudiante.activar();
        estudianteRepository.guardar(estudiante);
    }

    @Override
    public List<EstudianteResponse> ejecutar(BuscarEstudianteQuery query) {
        List<Estudiante> estudiantes = estudianteRepository.listarActivos();

        return estudiantes.stream()
                .map(EstudianteMapper::toResponse)
                .toList();
    }

    @Override
    public HistorialAcademicoResponse ejecutar(ConsultarHistorialAcademicoQuery query) {
        HistorialAcademicoResponse historial = new HistorialAcademicoResponse();
        historial.setEstudianteId(query.getEstudianteId());

        return historial;
    }

    @Override
    public List<EstudianteResponse> ejecutar(ListarEstudiantesRiesgoQuery query) {
        List<Estudiante> estudiantes = estudianteRepository.listarActivos();

        return estudiantes.stream()
                .map(EstudianteMapper::toResponse)
                .toList();
    }

    @Override
    public BigDecimal ejecutar(CalcularPromedioQuery query) {
        return BigDecimal.ZERO;
    }

    public EstudianteResponse registrarEstudianteCompleto(CrearEstudianteCommand command) {
        Estudiante estudiante = ejecutar(command);
        return EstudianteMapper.toResponse(estudiante);
    }

    public void procesarCambioCarrera(Long estudianteId, Long nuevaCarreraId) {
        Estudiante estudiante = ejecutar(estudianteId);

        if (!estudiante.isActivo()) {
            throw new BusinessRuleException("El estudiante no está activo");
        }
    }

    public void procesarGraduacion(Long estudianteId) {
        Estudiante estudiante = ejecutar(estudianteId);

        if (!estudiante.isActivo()) {
            throw new BusinessRuleException("El estudiante no está activo");
        }
    }

    private boolean esQueryVacia(BuscarEstudianteQuery query) {
        return query.getApellido() == null &&
                query.getNumeroDocumento() == null &&
                query.getEmail() == null;
    }
}

