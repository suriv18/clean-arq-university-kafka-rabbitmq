package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.math.BigDecimal;

/**
 * Command para actualizar una calificación
 *
 * ACTIVIDAD REAL: Profesor corrige una nota ingresada incorrectamente
 * Frecuencia: ALTA (durante periodo de calificaciones)
 *
 * Casos de uso:
 * - Error de digitación al ingresar nota
 * - Recalificación después de revisión de examen
 * - Corrección por reclamo justificado del estudiante
 * - Ajuste por error en rúbrica de evaluación
 *
 * Reglas de negocio:
 * - Solo el profesor puede actualizar (excepto con autorización)
 * - Debe registrarse el motivo del cambio (auditoría)
 * - Tiene plazo límite según reglamento
 * - Genera notificación al estudiante
 * - Se mantiene historial de cambios
 */
public class ActualizarCalificacionCommand {

    private Long calificacionId;      // ID de la calificación a actualizar
    private BigDecimal nuevaNota;     // Nueva nota (0-20 en Perú)
    private String motivo;            // Motivo del cambio (obligatorio)
    private Long autorizadoPorId;     // ID de quien autoriza (si no es el profesor)

    public ActualizarCalificacionCommand() {
    }

    public ActualizarCalificacionCommand(Long calificacionId, BigDecimal nuevaNota, String motivo) {
        this.calificacionId = calificacionId;
        this.nuevaNota = nuevaNota;
        this.motivo = motivo;
    }

    public ActualizarCalificacionCommand(Long calificacionId, double nuevaNota, String motivo) {
        this(calificacionId, BigDecimal.valueOf(nuevaNota), motivo);
    }

    // Getters y Setters
    public Long getCalificacionId() {
        return calificacionId;
    }

    public void setCalificacionId(Long calificacionId) {
        this.calificacionId = calificacionId;
    }

    public BigDecimal getNuevaNota() {
        return nuevaNota;
    }

    public void setNuevaNota(BigDecimal nuevaNota) {
        this.nuevaNota = nuevaNota;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Long getAutorizadoPorId() {
        return autorizadoPorId;
    }

    public void setAutorizadoPorId(Long autorizadoPorId) {
        this.autorizadoPorId = autorizadoPorId;
    }
}

