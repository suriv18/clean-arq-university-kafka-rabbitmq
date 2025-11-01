package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.time.LocalDate;
import java.util.List;

/**
 * Command para solicitar permiso del profesor
 *
 * ACTIVIDAD REAL: Profesor solicita permiso temporal (licencia, vacaciones, etc.)
 * Frecuencia: MEDIA (mensual)
 * Actor: Profesor
 *
 * Casos de uso:
 * - Profesor necesita permiso por enfermedad
 * - Solicitud de licencia por maternidad/paternidad
 * - Permiso por trámite personal urgente
 * - Participación en congreso/conferencia académica
 * - Permiso por duelo familiar
 *
 * Reglas de negocio:
 * - Requiere aprobación de dirección académica
 * - Debe planificar reemplazo para sus clases
 * - Con/sin goce de haber según tipo
 * - Afecta asistencia y carga horaria
 * - Notifica a estudiantes de las secciones afectadas
 */
public class SolicitarPermisoProfesorCommand {

    private Long profesorId;
    private TipoPermiso tipo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String motivo;                  // Justificación del permiso
    private boolean conGoceHaber;           // Con o sin goce de haber
    private String documentoSustento;       // URL del documento (cert. médico, etc.)
    private Long profesorReemplazoId;       // Profesor que cubrirá (opcional)
    private List<Long> seccionesAfectadas;  // Secciones que dicta

    public enum TipoPermiso {
        ENFERMEDAD("Permiso por Enfermedad"),
        LICENCIA_MATERNIDAD("Licencia por Maternidad"),
        LICENCIA_PATERNIDAD("Licencia por Paternidad"),
        PERSONAL("Permiso Personal"),
        ACADEMICO("Permiso Académico (Congreso/Capacitación)"),
        DUELO("Permiso por Duelo Familiar"),
        OTRO("Otro");

        private final String descripcion;

        TipoPermiso(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public SolicitarPermisoProfesorCommand() {
    }

    public SolicitarPermisoProfesorCommand(Long profesorId, TipoPermiso tipo,
                                          LocalDate fechaInicio, LocalDate fechaFin) {
        this.profesorId = profesorId;
        this.tipo = tipo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    // Getters y Setters
    public Long getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(Long profesorId) {
        this.profesorId = profesorId;
    }

    public TipoPermiso getTipo() {
        return tipo;
    }

    public void setTipo(TipoPermiso tipo) {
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

    public boolean isConGoceHaber() {
        return conGoceHaber;
    }

    public void setConGoceHaber(boolean conGoceHaber) {
        this.conGoceHaber = conGoceHaber;
    }

    public String getDocumentoSustento() {
        return documentoSustento;
    }

    public void setDocumentoSustento(String documentoSustento) {
        this.documentoSustento = documentoSustento;
    }

    public Long getProfesorReemplazoId() {
        return profesorReemplazoId;
    }

    public void setProfesorReemplazoId(Long profesorReemplazoId) {
        this.profesorReemplazoId = profesorReemplazoId;
    }

    public List<Long> getSeccionesAfectadas() {
        return seccionesAfectadas;
    }

    public void setSeccionesAfectadas(List<Long> seccionesAfectadas) {
        this.seccionesAfectadas = seccionesAfectadas;
    }
}

