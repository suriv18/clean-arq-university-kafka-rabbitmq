package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.time.LocalDate;
import java.util.List;

/**
 * Command para registrar asistencia de una clase
 *
 * ACTIVIDAD REAL: Profesor registra qué estudiantes asistieron a clase
 * Frecuencia: MUY ALTA (diaria, cada clase)
 *
 * Casos de uso:
 * - Profesor pasa lista al inicio de clase
 * - Registro de asistencia mediante app móvil
 * - Control de asistencia mínima (70% en Perú)
 *
 * Reglas de negocio:
 * - Solo el profesor asignado puede registrar
 * - No se puede registrar asistencia de fechas futuras
 * - Se puede rectificar asistencia dentro de 48 horas
 * - Afecta al cálculo de asistencia mínima
 */
public class RegistrarAsistenciaClaseCommand {

    private Long seccionId;                // Sección donde se tomó asistencia
    private LocalDate fecha;               // Fecha de la clase
    private String tema;                   // Tema tratado en la clase (opcional)
    private List<AsistenciaEstudiante> asistencias; // Lista de asistencias

    public RegistrarAsistenciaClaseCommand() {
        this.fecha = LocalDate.now();
    }

    // Getters y Setters
    public Long getSeccionId() {
        return seccionId;
    }

    public void setSeccionId(Long seccionId) {
        this.seccionId = seccionId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public List<AsistenciaEstudiante> getAsistencias() {
        return asistencias;
    }

    public void setAsistencias(List<AsistenciaEstudiante> asistencias) {
        this.asistencias = asistencias;
    }

    /**
     * DTO interno para cada estudiante
     */
    public static class AsistenciaEstudiante {
        private Long estudianteId;
        private boolean asistio;      // true = asistió, false = faltó
        private boolean justificado;  // true = falta justificada
        private String observacion;   // Observaciones (tardanza, etc.)

        public AsistenciaEstudiante() {
        }

        public AsistenciaEstudiante(Long estudianteId, boolean asistio) {
            this.estudianteId = estudianteId;
            this.asistio = asistio;
            this.justificado = false;
        }

        // Getters y Setters
        public Long getEstudianteId() {
            return estudianteId;
        }

        public void setEstudianteId(Long estudianteId) {
            this.estudianteId = estudianteId;
        }

        public boolean isAsistio() {
            return asistio;
        }

        public void setAsistio(boolean asistio) {
            this.asistio = asistio;
        }

        public boolean isJustificado() {
            return justificado;
        }

        public void setJustificado(boolean justificado) {
            this.justificado = justificado;
        }

        public String getObservacion() {
            return observacion;
        }

        public void setObservacion(String observacion) {
            this.observacion = observacion;
        }
    }
}

