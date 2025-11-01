package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Command para actualizar disponibilidad horaria del profesor
 *
 * ACTIVIDAD REAL: Profesor declara sus horarios disponibles para enseñar
 * Frecuencia: MEDIA (inicio de periodo académico o cuando cambia disponibilidad)
 * Actor: Profesor
 *
 * Casos de uso:
 * - Profesor tiene compromisos externos y necesita bloquear horarios
 * - Inicio de periodo: declarar disponibilidad para nueva asignación
 * - Cambio de disponibilidad por motivos personales/académicos
 * - Profesor de tiempo parcial define días/horas disponibles
 *
 * Reglas de negocio:
 * - Usado para asignación automática/manual de horarios
 * - No puede cambiar si ya tiene secciones asignadas sin coordinación
 * - Bloques mínimos de 2 horas
 * - Debe cubrir carga horaria mínima según contrato
 */
public class ActualizarDisponibilidadProfesorCommand {

    private Long profesorId;
    private LocalDate vigenciaDesde;     // Desde cuándo aplica
    private LocalDate vigenciaHasta;     // Hasta cuándo (puede ser fin de semestre)
    private List<BloqueDisponibilidad> bloques; // Lista de bloques disponibles
    private String observaciones;        // Observaciones adicionales

    public ActualizarDisponibilidadProfesorCommand() {
    }

    public ActualizarDisponibilidadProfesorCommand(Long profesorId, LocalDate vigenciaDesde) {
        this.profesorId = profesorId;
        this.vigenciaDesde = vigenciaDesde;
    }

    /**
     * Bloque de disponibilidad horaria
     */
    public static class BloqueDisponibilidad {
        private DiaSemana dia;
        private LocalTime horaInicio;
        private LocalTime horaFin;
        private boolean preferido;  // Si es horario preferido del profesor

        public enum DiaSemana {
            LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO
        }

        public BloqueDisponibilidad() {
        }

        public BloqueDisponibilidad(DiaSemana dia, LocalTime horaInicio, LocalTime horaFin) {
            this.dia = dia;
            this.horaInicio = horaInicio;
            this.horaFin = horaFin;
            this.preferido = false;
        }

        // Getters y Setters
        public DiaSemana getDia() {
            return dia;
        }

        public void setDia(DiaSemana dia) {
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

        public boolean isPreferido() {
            return preferido;
        }

        public void setPreferido(boolean preferido) {
            this.preferido = preferido;
        }
    }

    // Getters y Setters principales
    public Long getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(Long profesorId) {
        this.profesorId = profesorId;
    }

    public LocalDate getVigenciaDesde() {
        return vigenciaDesde;
    }

    public void setVigenciaDesde(LocalDate vigenciaDesde) {
        this.vigenciaDesde = vigenciaDesde;
    }

    public LocalDate getVigenciaHasta() {
        return vigenciaHasta;
    }

    public void setVigenciaHasta(LocalDate vigenciaHasta) {
        this.vigenciaHasta = vigenciaHasta;
    }

    public List<BloqueDisponibilidad> getBloques() {
        return bloques;
    }

    public void setBloques(List<BloqueDisponibilidad> bloques) {
        this.bloques = bloques;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}

