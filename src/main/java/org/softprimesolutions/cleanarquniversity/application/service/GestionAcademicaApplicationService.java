package org.softprimesolutions.cleanarquniversity.application.service;

import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;
import org.softprimesolutions.cleanarquniversity.domain.repository.SeccionRepository;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.PeriodoAcademico;
import org.softprimesolutions.cleanarquniversity.shared.event.DomainEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Application Service para gestión académica
 *
 * Coordina operaciones que cruzan múltiples agregados
 * relacionadas con la planificación y gestión académica.
 */
@Service
@Transactional
public class GestionAcademicaApplicationService {

    private final SeccionRepository seccionRepository;
    private final DomainEventPublisher eventPublisher;

    public GestionAcademicaApplicationService(
            SeccionRepository seccionRepository,
            DomainEventPublisher eventPublisher) {
        this.seccionRepository = seccionRepository;
        this.eventPublisher = eventPublisher;
    }

    /**
     * Proceso de apertura de periodo académico
     *
     * Requiere:
     * 1. Crear secciones para el nuevo periodo
     * 2. Asignar profesores
     * 3. Definir horarios
     * 4. Publicar oferta académica
     */
    public void abrirPeriodoAcademico(PeriodoAcademico periodo) {
        // Proceso complejo que coordina creación de múltiples secciones
        // y configuración del periodo académico

        // 1. Validar que el periodo no esté ya abierto
        List<Seccion> seccionesExistentes = seccionRepository.buscarPorPeriodo(periodo);
        if (!seccionesExistentes.isEmpty()) {
            throw new IllegalStateException("El periodo " + periodo.getValor() + " ya tiene secciones creadas");
        }

        // 2. Aquí se coordinarían:
        // - Copiar secciones del periodo anterior como plantilla
        // - Asignar profesores disponibles
        // - Definir horarios sin conflictos
        // - Configurar aulas

        // 3. Publicar evento
        // eventPublisher.publish(new PeriodoAcademicoAbiertoEvent(periodo));
    }

    /**
     * Proceso de cierre de periodo académico
     *
     * Requiere:
     * 1. Cerrar matrículas
     * 2. Procesar calificaciones pendientes
     * 3. Generar reportes finales
     * 4. Archivar información del periodo
     */
    public void cerrarPeriodoAcademico(PeriodoAcademico periodo) {
        // 1. Obtener todas las secciones del periodo
        List<Seccion> secciones = seccionRepository.buscarPorPeriodo(periodo);

        if (secciones.isEmpty()) {
            throw new IllegalArgumentException("No hay secciones para el periodo: " + periodo.getValor());
        }

        // 2. Desactivar todas las secciones
        secciones.forEach(seccion -> {
            seccion.desactivar();
            seccionRepository.guardar(seccion);
        });

        // 3. Aquí se coordinarían:
        // - Verificar que todas las matrículas tienen calificación
        // - Generar reportes estadísticos del periodo
        // - Archivar información
        // - Actualizar estado académico de estudiantes

        // 4. Publicar evento
        // eventPublisher.publish(new PeriodoAcademicoCerradoEvent(periodo));
    }

    /**
     * Proceso de reasignación masiva de secciones
     *
     * Se usa cuando un profesor no puede continuar
     * y hay que reasignar todas sus secciones
     */
    public void reasignarSeccionesProfesor(Long profesorActualId, Long nuevoProfesorId, PeriodoAcademico periodo) {
        // 1. Buscar secciones del profesor en el periodo
        List<Seccion> seccionesProfesor = seccionRepository.buscarPorProfesorId(profesorActualId);

        // 2. Filtrar solo las del periodo actual
        List<Seccion> seccionesPeriodo = seccionesProfesor.stream()
                .filter(s -> s.getPeriodoAcademico().equals(periodo))
                .collect(Collectors.toList());

        if (seccionesPeriodo.isEmpty()) {
            throw new IllegalArgumentException(
                "El profesor no tiene secciones asignadas en el periodo: " + periodo.getValor()
            );
        }

        // 3. Reasignar cada sección
        // Nota: Necesitaría un método en Seccion para cambiar profesor
        // Por ahora solo guardamos para mostrar el flujo
        seccionesPeriodo.forEach(seccion -> {
            // seccion.reasignarProfesor(nuevoProfesorId);
            seccionRepository.guardar(seccion);
        });

        // 4. Publicar evento
        // eventPublisher.publish(new SeccionesReasignadasEvent(profesorActualId, nuevoProfesorId));
    }

    /**
     * Reporte de ocupación de secciones
     *
     * Calcula estadísticas de ocupación para planificación
     */
    public ReporteOcupacion generarReporteOcupacion(PeriodoAcademico periodo) {
        List<Seccion> secciones = seccionRepository.buscarPorPeriodo(periodo);

        if (secciones.isEmpty()) {
            throw new IllegalArgumentException("No hay secciones para el periodo: " + periodo.getValor());
        }

        // Calcular estadísticas
        int totalSecciones = secciones.size();
        int totalCapacidad = secciones.stream()
                .mapToInt(Seccion::getCapacidadMaxima)
                .sum();
        int totalMatriculados = secciones.stream()
                .mapToInt(Seccion::getMatriculados)
                .sum();

        double porcentajeOcupacion = (totalMatriculados * 100.0) / totalCapacidad;

        // Contar secciones llenas, medias y vacías
        long seccionesLlenas = secciones.stream()
                .filter(s -> s.getMatriculados() >= s.getCapacidadMaxima() * 0.9)
                .count();

        long seccionesMedias = secciones.stream()
                .filter(s -> s.getMatriculados() >= s.getCapacidadMaxima() * 0.5
                          && s.getMatriculados() < s.getCapacidadMaxima() * 0.9)
                .count();

        long seccionesVacias = secciones.stream()
                .filter(s -> s.getMatriculados() < s.getCapacidadMaxima() * 0.5)
                .count();

        return new ReporteOcupacion(
            periodo.getValor(),
            totalSecciones,
            totalCapacidad,
            totalMatriculados,
            porcentajeOcupacion,
            seccionesLlenas,
            seccionesMedias,
            seccionesVacias
        );
    }

    // Clase para el reporte de ocupación
    public static class ReporteOcupacion {
        private final String periodo;
        private final int totalSecciones;
        private final int totalCapacidad;
        private final int totalMatriculados;
        private final double porcentajeOcupacion;
        private final long seccionesLlenas;
        private final long seccionesMedias;
        private final long seccionesVacias;

        public ReporteOcupacion(String periodo, int totalSecciones, int totalCapacidad,
                                int totalMatriculados, double porcentajeOcupacion,
                                long seccionesLlenas, long seccionesMedias, long seccionesVacias) {
            this.periodo = periodo;
            this.totalSecciones = totalSecciones;
            this.totalCapacidad = totalCapacidad;
            this.totalMatriculados = totalMatriculados;
            this.porcentajeOcupacion = porcentajeOcupacion;
            this.seccionesLlenas = seccionesLlenas;
            this.seccionesMedias = seccionesMedias;
            this.seccionesVacias = seccionesVacias;
        }

        // Getters
        public String getPeriodo() { return periodo; }
        public int getTotalSecciones() { return totalSecciones; }
        public int getTotalCapacidad() { return totalCapacidad; }
        public int getTotalMatriculados() { return totalMatriculados; }
        public double getPorcentajeOcupacion() { return porcentajeOcupacion; }
        public long getSeccionesLlenas() { return seccionesLlenas; }
        public long getSeccionesMedias() { return seccionesMedias; }
        public long getSeccionesVacias() { return seccionesVacias; }
    }
}

