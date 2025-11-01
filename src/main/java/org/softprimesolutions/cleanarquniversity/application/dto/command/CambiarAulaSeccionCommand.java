package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para cambiar aula de sección
 *
 * ACTIVIDAD REAL: Reubicar sección a otra aula
 * Frecuencia: MEDIA (durante periodo académico)
 * Actor: Coordinador Académico
 *
 * Casos de uso:
 * - Aula en mantenimiento o reparación
 * - Número de estudiantes excede capacidad
 * - Necesidad de aula especializada (laboratorio, etc.)
 * - Optimización de uso de espacios
 *
 * Reglas de negocio:
 * - Verificar disponibilidad del aula en ese horario
 * - Capacidad del aula >= número de matriculados
 * - Aula debe tener equipamiento necesario
 * - Notificar a estudiantes y profesor
 */
public class CambiarAulaSeccionCommand {

    private Long seccionId;         // Sección a reubicar
    private String nuevaAula;       // Código/nombre de la nueva aula
    private String motivo;          // Motivo del cambio
    private boolean notificar;      // Si se notifica a afectados

    public CambiarAulaSeccionCommand() {
        this.notificar = true;
    }

    public CambiarAulaSeccionCommand(Long seccionId, String nuevaAula, String motivo) {
        this();
        this.seccionId = seccionId;
        this.nuevaAula = nuevaAula;
        this.motivo = motivo;
    }

    // Getters y Setters
    public Long getSeccionId() {
        return seccionId;
    }

    public void setSeccionId(Long seccionId) {
        this.seccionId = seccionId;
    }

    public String getNuevaAula() {
        return nuevaAula;
    }

    public void setNuevaAula(String nuevaAula) {
        this.nuevaAula = nuevaAula;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public boolean isNotificar() {
        return notificar;
    }

    public void setNotificar(boolean notificar) {
        this.notificar = notificar;
    }
}

