package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.time.LocalTime;
import java.util.List;

/**
 * Command para cambiar horario de sección
 *
 * ACTIVIDAD REAL: Modificar horario de sección por conflicto o necesidad
 * Frecuencia: MEDIA (durante periodo académico)
 * Actor: Coordinador Académico
 *
 * Casos de uso:
 * - Conflicto con horario de otra sección del profesor
 * - Aula no disponible en el horario asignado
 * - Solicitud de estudiantes por conflicto mayoritario
 * - Optimización de uso de espacios
 *
 * Reglas de negocio:
 * - Requiere verificar disponibilidad de profesor
 * - Verificar disponibilidad de aula
 * - No conflicto con otras secciones del mismo curso
 * - Notificar a todos los estudiantes matriculados
 * - Solo permitido antes de cierta fecha límite
 */
public class CambiarHorarioSeccionCommand {

    private Long seccionId;                // Sección a modificar
    private List<BloqueHorario> nuevosHorarios; // Nuevos bloques de horario
    private String motivo;                 // Motivo del cambio
    private boolean notificarEstudiantes;  // Si se notifica a estudiantes

    public CambiarHorarioSeccionCommand() {
        this.notificarEstudiantes = true;
    }

    public CambiarHorarioSeccionCommand(Long seccionId, String motivo) {
        this();
        this.seccionId = seccionId;
        this.motivo = motivo;
    }

    /**
     * Bloque de horario
     */
    public static class BloqueHorario {
        private String dia;          // LUNES, MARTES, etc.
        private LocalTime horaInicio;
        private LocalTime horaFin;

        public BloqueHorario() {
        }

        public BloqueHorario(String dia, LocalTime horaInicio, LocalTime horaFin) {
            this.dia = dia;
            this.horaInicio = horaInicio;
            this.horaFin = horaFin;
        }

        // Getters y Setters
        public String getDia() {
            return dia;
        }

        public void setDia(String dia) {
            this.dia = dia;
        }

        public LocalTime getHoraInicio() {
            return horaInicio;
        }

        public void setHoraInicio(LocalTime horaInicio) {
            this.horaInicio = horaInicio;
        }

        public LocalTime getHoraFin() {
            return horaFin;
        }

        public void setHoraFin(LocalTime horaFin) {
            this.horaFin = horaFin;
        }
    }

    // Getters y Setters
    public Long getSeccionId() {
        return seccionId;
    }

    public void setSeccionId(Long seccionId) {
        this.seccionId = seccionId;
    }

    public List<BloqueHorario> getNuevosHorarios() {
        return nuevosHorarios;
    }

    public void setNuevosHorarios(List<BloqueHorario> nuevosHorarios) {
        this.nuevosHorarios = nuevosHorarios;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public boolean isNotificarEstudiantes() {
        return notificarEstudiantes;
    }

    public void setNotificarEstudiantes(boolean notificarEstudiantes) {
        this.notificarEstudiantes = notificarEstudiantes;
    }
}

