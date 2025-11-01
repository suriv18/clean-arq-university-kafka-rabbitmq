package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para resolver solicitud de ampliación de cupo
 *
 * ACTIVIDAD REAL: Coordinador aprueba o rechaza solicitud de cupo adicional
 * Frecuencia: ALTA (durante matrícula)
 * Actor: Coordinador Académico
 *
 * Casos de uso:
 * - Aprobar solicitud si hay espacio físico
 * - Rechazar si no hay capacidad
 * - Aprobar para casos especiales (último ciclo, etc.)
 *
 * Reglas de negocio:
 * - Solo personal autorizado puede resolver
 * - Debe justificar la decisión
 * - Si aprueba: incrementa capacidad y matricula
 * - Si rechaza: notifica al estudiante
 */
public class ResolverSolicitudCupoCommand {

    private Long solicitudId;           // ID de la solicitud
    private boolean aprobado;           // true = aprobado, false = rechazado
    private String observaciones;       // Observaciones de la decisión
    private Long resueltoPortId;        // ID de quien resuelve

    public ResolverSolicitudCupoCommand() {
    }

    public ResolverSolicitudCupoCommand(Long solicitudId, boolean aprobado, String observaciones) {
        this.solicitudId = solicitudId;
        this.aprobado = aprobado;
        this.observaciones = observaciones;
    }

    // Getters y Setters
    public Long getSolicitudId() {
        return solicitudId;
    }

    public void setSolicitudId(Long solicitudId) {
        this.solicitudId = solicitudId;
    }

    public boolean isAprobado() {
        return aprobado;
    }

    public void setAprobado(boolean aprobado) {
        this.aprobado = aprobado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Long getResueltoPorId() {
        return resueltoPortId;
    }

    public void setResueltoPorId(Long resueltoPortId) {
        this.resueltoPortId = resueltoPortId;
    }
}

