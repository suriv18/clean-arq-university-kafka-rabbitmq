package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.time.LocalDate;

/**
 * Command para solicitar licencia de estudios
 *
 * ACTIVIDAD REAL: Estudiante solicita suspender estudios temporalmente
 * Frecuencia: BAJA (por periodo)
 * Actor: Estudiante
 *
 * Casos de uso:
 * - Problemas económicos temporales
 * - Problemas de salud
 * - Obligaciones laborales
 * - Embarazo/maternidad
 * - Viaje al extranjero temporal
 *
 * Reglas de negocio:
 * - Máximo 2 periodos consecutivos
 * - Requiere justificación
 * - Anula matrículas del periodo actual
 * - Reserva cupo para reincorporación
 * - No afecta historial académico
 */
public class SolicitarLicenciaEstudianteCommand {

    private Long estudianteId;
    private TipoLicencia tipo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;           // Fecha estimada de retorno
    private String motivo;
    private String documentoSustento;
    private Integer periodosLicencia;     // Número de periodos (1 o 2)

    public enum TipoLicencia {
        ECONOMICA("Licencia por Motivos Económicos"),
        SALUD("Licencia por Salud"),
        LABORAL("Licencia por Obligaciones Laborales"),
        MATERNIDAD("Licencia por Maternidad"),
        PERSONAL("Licencia por Motivos Personales"),
        ACADEMICA("Licencia Académica (Intercambio/Estudio)");

        private final String descripcion;

        TipoLicencia(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public SolicitarLicenciaEstudianteCommand() {
        this.periodosLicencia = 1;
    }

    public SolicitarLicenciaEstudianteCommand(Long estudianteId, TipoLicencia tipo,
                                             LocalDate fechaInicio, String motivo) {
        this();
        this.estudianteId = estudianteId;
        this.tipo = tipo;
        this.fechaInicio = fechaInicio;
        this.motivo = motivo;
    }

    // Getters y Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public TipoLicencia getTipo() {
        return tipo;
    }

    public void setTipo(TipoLicencia tipo) {
        this.tipo = tipo;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDocumentoSustento() {
        return documentoSustento;
    }

    public void setDocumentoSustento(String documentoSustento) {
        this.documentoSustento = documentoSustento;
    }

    public Integer getPeriodosLicencia() {
        return periodosLicencia;
    }

    public void setPeriodosLicencia(Integer periodosLicencia) {
        this.periodosLicencia = periodosLicencia;
    }
}

