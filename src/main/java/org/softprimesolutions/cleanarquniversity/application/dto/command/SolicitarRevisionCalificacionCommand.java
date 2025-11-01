package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para solicitar revisión de calificación
 *
 * ACTIVIDAD REAL: Estudiante solicita que se revise su examen/nota
 * Frecuencia: MEDIA (después de publicar notas)
 * Actor: Estudiante
 *
 * Casos de uso:
 * - Error en suma de puntos
 * - Respuesta marcada incorrecta pero es correcta
 * - Criterio de calificación no claro
 * - Solicitud de recalificación
 *
 * Reglas de negocio:
 * - Solo dentro de plazo establecido (ej: 3 días)
 * - Debe justificar la solicitud
 * - Puede tener costo administrativo
 * - Requiere aprobación del profesor
 * - Puede mantener, subir o bajar nota
 */
public class SolicitarRevisionCalificacionCommand {

    private Long calificacionId;        // ID de la calificación a revisar
    private String motivo;              // Justificación de la solicitud
    private String detalleReclamo;      // Detalle específico del reclamo
    private String documentoSustento;   // URL evidencia (foto del examen, etc.)

    public SolicitarRevisionCalificacionCommand() {
    }

    public SolicitarRevisionCalificacionCommand(Long calificacionId, String motivo, String detalleReclamo) {
        this.calificacionId = calificacionId;
        this.motivo = motivo;
        this.detalleReclamo = detalleReclamo;
    }

    // Getters y Setters
    public Long getCalificacionId() {
        return calificacionId;
    }

    public void setCalificacionId(Long calificacionId) {
        this.calificacionId = calificacionId;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDetalleReclamo() {
        return detalleReclamo;
    }

    public void setDetalleReclamo(String detalleReclamo) {
        this.detalleReclamo = detalleReclamo;
    }

    public String getDocumentoSustento() {
        return documentoSustento;
    }

    public void setDocumentoSustento(String documentoSustento) {
        this.documentoSustento = documentoSustento;
    }
}

