package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para reincorporar estudiante después de licencia
 *
 * ACTIVIDAD REAL: Estudiante retorna después de licencia
 * Frecuencia: BAJA (según licencias otorgadas)
 * Actor: Estudiante o Coordinador Académico
 *
 * Casos de uso:
 * - Retorno después de licencia por salud
 * - Retorno después de licencia económica
 * - Retorno anticipado de licencia
 * - Reactivación después de periodo sabático
 *
 * Reglas de negocio:
 * - Solo si tuvo licencia aprobada
 * - Dentro del plazo permitido
 * - Activa nuevamente al estudiante
 * - Permite matricularse en nuevo periodo
 * - Verifica que no tenga deudas pendientes
 */
public class ReincorporarEstudianteCommand {

    private Long estudianteId;
    private String observaciones;        // Observaciones de la reincorporación
    private boolean verificarDeudas;     // Si verifica deudas antes de reincorporar

    public ReincorporarEstudianteCommand() {
        this.verificarDeudas = true;
    }

    public ReincorporarEstudianteCommand(Long estudianteId, String observaciones) {
        this();
        this.estudianteId = estudianteId;
        this.observaciones = observaciones;
    }

    // Getters y Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public boolean isVerificarDeudas() {
        return verificarDeudas;
    }

    public void setVerificarDeudas(boolean verificarDeudas) {
        this.verificarDeudas = verificarDeudas;
    }
}

