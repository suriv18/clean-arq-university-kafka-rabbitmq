package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para rectificar una matrícula
 *
 * ACTIVIDAD REAL: Corregir error en matrícula (curso equivocado, sección incorrecta)
 * Frecuencia: ALTA (durante primeras semanas del periodo)
 *
 * Casos de uso:
 * - Estudiante se matriculó en sección equivocada
 * - Error en el horario (no había visto el conflicto)
 * - Cambio de sección por recomendación del asesor
 * - Curso no corresponde al plan de estudios
 *
 * Reglas de negocio:
 * - Solo permitido en las primeras 2 semanas del ciclo
 * - Libera cupo en sección antigua
 * - Ocupa cupo en sección nueva (si hay disponible)
 * - Puede requerir ajuste de pago si hay diferencia
 * - Requiere autorización según política
 */
public class RectificarMatriculaCommand {

    private Long matriculaActualId;    // Matrícula a rectificar
    private Long nuevaSeccionId;       // Nueva sección a la que se cambia
    private String motivo;             // Motivo de la rectificación
    private boolean requiereAprobacion; // Si requiere aprobación del coordinador

    public RectificarMatriculaCommand() {
    }

    public RectificarMatriculaCommand(Long matriculaActualId, Long nuevaSeccionId, String motivo) {
        this.matriculaActualId = matriculaActualId;
        this.nuevaSeccionId = nuevaSeccionId;
        this.motivo = motivo;
        this.requiereAprobacion = false;
    }

    // Getters y Setters
    public Long getMatriculaActualId() {
        return matriculaActualId;
    }

    public void setMatriculaActualId(Long matriculaActualId) {
        this.matriculaActualId = matriculaActualId;
    }

    public Long getNuevaSeccionId() {
        return nuevaSeccionId;
    }

    public void setNuevaSeccionId(Long nuevaSeccionId) {
        this.nuevaSeccionId = nuevaSeccionId;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public boolean isRequiereAprobacion() {
        return requiereAprobacion;
    }

    public void setRequiereAprobacion(boolean requiereAprobacion) {
        this.requiereAprobacion = requiereAprobacion;
    }
}

