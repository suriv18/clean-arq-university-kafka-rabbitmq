package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.math.BigDecimal;
import java.util.List;

/**
 * Command para registrar calificaciones masivas
 *
 * ACTIVIDAD REAL: Profesor sube notas de toda una sección de una vez
 * Frecuencia: MEDIA (fin de cada periodo de evaluación)
 * Actor: Profesor
 *
 * Casos de uso:
 * - Subir notas de examen parcial de toda la sección
 * - Subir notas de examen final
 * - Subir notas de trabajos/prácticas
 * - Importar notas desde Excel
 *
 * Reglas de negocio:
 * - Solo el profesor asignado puede registrar
 * - Validar que todos los estudiantes estén matriculados
 * - Notas en rango válido (0-20 en Perú)
 * - Permite observaciones por estudiante
 * - Genera notificación masiva
 */
public class RegistrarCalificacionesMasivasCommand {

    private Long seccionId;              // Sección donde se registran notas
    private String tipoEvaluacion;       // PARCIAL, FINAL, PRACTICA, etc.
    private List<CalificacionEstudiante> calificaciones;
    private String observacionesGenerales; // Observaciones para toda la sección

    public RegistrarCalificacionesMasivasCommand() {
    }

    public RegistrarCalificacionesMasivasCommand(Long seccionId, String tipoEvaluacion) {
        this.seccionId = seccionId;
        this.tipoEvaluacion = tipoEvaluacion;
    }

    /**
     * Calificación de un estudiante
     */
    public static class CalificacionEstudiante {
        private Long estudianteId;
        private BigDecimal nota;
        private String observacion;       // Observación específica del estudiante

        public CalificacionEstudiante() {
        }

        public CalificacionEstudiante(Long estudianteId, BigDecimal nota) {
            this.estudianteId = estudianteId;
            this.nota = nota;
        }

        public CalificacionEstudiante(Long estudianteId, double nota) {
            this(estudianteId, BigDecimal.valueOf(nota));
        }

        // Getters y Setters
        public Long getEstudianteId() {
            return estudianteId;
        }

        public void setEstudianteId(Long estudianteId) {
            this.estudianteId = estudianteId;
        }

        public BigDecimal getNota() {
            return nota;
        }

        public void setNota(BigDecimal nota) {
            this.nota = nota;
        }

        public String getObservacion() {
            return observacion;
        }

        public void setObservacion(String observacion) {
            this.observacion = observacion;
        }
    }

    // Getters y Setters
    public Long getSeccionId() {
        return seccionId;
    }

    public void setSeccionId(Long seccionId) {
        this.seccionId = seccionId;
    }

    public String getTipoEvaluacion() {
        return tipoEvaluacion;
    }

    public void setTipoEvaluacion(String tipoEvaluacion) {
        this.tipoEvaluacion = tipoEvaluacion;
    }

    public List<CalificacionEstudiante> getCalificaciones() {
        return calificaciones;
    }

    public void setCalificaciones(List<CalificacionEstudiante> calificaciones) {
        this.calificaciones = calificaciones;
    }

    public String getObservacionesGenerales() {
        return observacionesGenerales;
    }

    public void setObservacionesGenerales(String observacionesGenerales) {
        this.observacionesGenerales = observacionesGenerales;
    }
}

