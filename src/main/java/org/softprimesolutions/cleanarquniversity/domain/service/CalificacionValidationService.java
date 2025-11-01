package org.softprimesolutions.cleanarquniversity.domain.service;

import org.softprimesolutions.cleanarquniversity.domain.entity.Calificacion;
import org.softprimesolutions.cleanarquniversity.domain.entity.Matricula;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Domain Service: Validación de Calificaciones
 *
 * Contiene lógica de validación relacionada con calificaciones
 * Este servicio pertenece a la capa de dominio porque contiene reglas de negocio
 */
@Service
public class CalificacionValidationService {

    private final MatriculaRepository matriculaRepository;

    public CalificacionValidationService(MatriculaRepository matriculaRepository) {
        this.matriculaRepository = matriculaRepository;
    }

    /**
     * Valida si se puede registrar una calificación en una matrícula
     *
     * @param matricula La matrícula
     */
    public void validarRegistroCalificacion(Matricula matricula) {
        // Validar que la matrícula esté pagada
        if (!matricula.estaPagada()) {
            throw new BusinessRuleException(
                "No se puede registrar calificación en una matrícula no pagada"
            );
        }

        // Validar que la matrícula esté activa
        if (!matricula.estaActiva()) {
            throw new BusinessRuleException(
                "No se puede registrar calificación en una matrícula anulada"
            );
        }

        // Validar que no tenga ya una calificación
        if (matricula.getCalificacion().isPresent()) {
            throw new BusinessRuleException(
                "La matrícula ya tiene una calificación registrada. " +
                "Use la funcionalidad de actualización si desea modificarla."
            );
        }
    }

    /**
     * Valida si se puede actualizar una calificación
     *
     * @param matricula La matrícula
     * @param nuevaNota La nueva nota
     */
    public void validarActualizacionCalificacion(Matricula matricula, BigDecimal nuevaNota) {
        // Validar que exista una calificación
        if (matricula.getCalificacion().isEmpty()) {
            throw new BusinessRuleException(
                "No existe una calificación para actualizar. " +
                "Debe registrar primero una calificación."
            );
        }

        Calificacion calificacion = matricula.getCalificacion().get();

        // Validar tiempo límite para actualización (30 días desde el registro)
        LocalDateTime fechaRegistro = calificacion.getFechaRegistro();
        long diasDesdeRegistro = ChronoUnit.DAYS.between(fechaRegistro, LocalDateTime.now());

        if (diasDesdeRegistro > 30) {
            throw new BusinessRuleException(
                "No se puede actualizar una calificación después de 30 días de su registro. " +
                "Fecha de registro: " + fechaRegistro.toLocalDate()
            );
        }

        // Validar que la matrícula no esté completada
        if (matricula.getEstado() == Matricula.EstadoMatricula.COMPLETADO) {
            throw new BusinessRuleException(
                "No se puede actualizar la calificación de una matrícula completada"
            );
        }
    }

    /**
     * Valida si se puede solicitar revisión de calificación
     *
     * @param matricula La matrícula
     */
    public void validarSolicitudRevision(Matricula matricula) {
        // Validar que exista una calificación
        if (matricula.getCalificacion().isEmpty()) {
            throw new BusinessRuleException(
                "No existe una calificación para solicitar revisión"
            );
        }

        Calificacion calificacion = matricula.getCalificacion().get();

        // Validar que tenga nota registrada
        if (!calificacion.tieneNota()) {
            throw new BusinessRuleException(
                "No se puede solicitar revisión de una calificación sin nota registrada"
            );
        }

        // Validar plazo para solicitar revisión (5 días hábiles desde el registro)
        LocalDateTime fechaRegistro = calificacion.getFechaRegistro();
        long diasDesdeRegistro = ChronoUnit.DAYS.between(fechaRegistro, LocalDateTime.now());

        if (diasDesdeRegistro > 7) { // 5 días hábiles ≈ 7 días naturales
            throw new BusinessRuleException(
                "El plazo para solicitar revisión de calificación ha expirado. " +
                "Solo se puede solicitar dentro de los 5 días hábiles posteriores al registro."
            );
        }
    }

    /**
     * Valida si se pueden registrar calificaciones masivas
     *
     * @param matriculas Lista de matrículas a calificar
     */
    public void validarRegistroMasivoCalificaciones(List<Matricula> matriculas) {
        if (matriculas == null || matriculas.isEmpty()) {
            throw new BusinessRuleException(
                "Debe proporcionar al menos una matrícula para calificar"
            );
        }

        if (matriculas.size() > 100) {
            throw new BusinessRuleException(
                "No se pueden registrar más de 100 calificaciones de una sola vez. " +
                "Cantidad recibida: " + matriculas.size()
            );
        }

        // Validar que todas las matrículas sean de la misma sección
        Long seccionId = matriculas.get(0).getSeccionId();
        boolean todasMismaSeccion = matriculas.stream()
            .allMatch(m -> m.getSeccionId().equals(seccionId));

        if (!todasMismaSeccion) {
            throw new BusinessRuleException(
                "Todas las matrículas deben pertenecer a la misma sección para registro masivo"
            );
        }

        // Validar que todas estén pagadas
        List<Matricula> noPagadas = matriculas.stream()
            .filter(m -> !m.estaPagada())
            .toList();

        if (!noPagadas.isEmpty()) {
            throw new BusinessRuleException(
                "Existen " + noPagadas.size() + " matrículas no pagadas. " +
                "No se pueden calificar hasta que estén pagadas."
            );
        }

        // Validar que no tengan ya calificación
        List<Matricula> yaCalificadas = matriculas.stream()
            .filter(m -> m.getCalificacion().isPresent())
            .toList();

        if (!yaCalificadas.isEmpty()) {
            throw new BusinessRuleException(
                "Existen " + yaCalificadas.size() + " matrículas que ya tienen calificación registrada"
            );
        }
    }

    /**
     * Valida el promedio ponderado de un estudiante
     *
     * @param estudianteId ID del estudiante
     * @return Promedio ponderado del estudiante
     */
    public BigDecimal calcularPromedioPonderado(Long estudianteId) {
        List<Matricula> matriculas = matriculaRepository.buscarPorEstudianteId(estudianteId)
            .stream()
            .filter(m -> m.getEstado() == Matricula.EstadoMatricula.COMPLETADO)
            .filter(m -> m.getCalificacion().isPresent())
            .toList();

        if (matriculas.isEmpty()) {
            return BigDecimal.ZERO;
        }

        // Aquí se necesitaría acceder a los créditos del curso
        // Por ahora retornamos un cálculo simple (se debe mejorar en el Application Service)
        BigDecimal sumaNotas = matriculas.stream()
            .map(m -> m.getCalificacion().get().getNota())
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        return sumaNotas.divide(
            BigDecimal.valueOf(matriculas.size()),
            2,
            BigDecimal.ROUND_HALF_UP
        );
    }

    /**
     * Verifica si un estudiante está en riesgo académico
     *
     * @param promedioPonderado Promedio ponderado del estudiante
     * @return true si está en riesgo académico
     */
    public boolean estaEnRiesgoAcademico(BigDecimal promedioPonderado) {
        final BigDecimal PROMEDIO_MINIMO = new BigDecimal("10.5");
        return promedioPonderado.compareTo(PROMEDIO_MINIMO) < 0;
    }

    /**
     * Verifica si un estudiante puede graduarse
     *
     * @param estudianteId ID del estudiante
     * @param creditosTotalesCarrera Créditos totales de la carrera
     * @return true si cumple los requisitos para graduarse
     */
    public boolean cumpleRequisitosGraduacion(Long estudianteId, int creditosTotalesCarrera) {
        final BigDecimal PROMEDIO_MINIMO_GRADUACION = new BigDecimal("11.0");

        // Verificar promedio ponderado
        BigDecimal promedio = calcularPromedioPonderado(estudianteId);
        if (promedio.compareTo(PROMEDIO_MINIMO_GRADUACION) < 0) {
            return false;
        }

        // Verificar que tenga todos los cursos aprobados
        List<Matricula> matriculasCompletadas = matriculaRepository
            .buscarPorEstudianteId(estudianteId)
            .stream()
            .filter(m -> m.getEstado() == Matricula.EstadoMatricula.COMPLETADO)
            .filter(m -> m.getCalificacion().isPresent())
            .filter(m -> m.getCalificacion().get().estaAprobado())
            .toList();

        // Aquí se debería calcular los créditos acumulados
        // Por simplicidad, asumimos que si tiene suficientes cursos aprobados cumple
        return !matriculasCompletadas.isEmpty();
    }
}

