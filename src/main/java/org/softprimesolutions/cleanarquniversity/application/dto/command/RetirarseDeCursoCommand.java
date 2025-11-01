package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para retirarse de un curso
 *
 * ACTIVIDAD REAL: Estudiante se retira de un curso antes del plazo límite
 * Frecuencia: MUY ALTA (diaria/semanal durante periodo de ajustes)
 *
 * Casos de uso:
 * - Estudiante descubre que el horario tiene conflicto
 * - Estudiante decide reducir su carga académica
 * - Estudiante se retira para tomar el curso con otro profesor
 *
 * Reglas de negocio:
 * - Solo permitido antes de la fecha límite de retiro
 * - Libera cupo en la sección
 * - Puede generar reembolso parcial según fecha
 * - Se registra en historial académico
 */
public class RetirarseDeCursoCommand {

    private Long matriculaId;      // ID de la matrícula a retirar
    private String motivo;          // Motivo del retiro (opcional pero recomendado)
    private boolean solicitarReembolso; // Si solicita devolución del pago

    public RetirarseDeCursoCommand() {
    }

    public RetirarseDeCursoCommand(Long matriculaId, String motivo) {
        this.matriculaId = matriculaId;
        this.motivo = motivo;
        this.solicitarReembolso = false;
    }

    // Getters y Setters
    public Long getMatriculaId() {
        return matriculaId;
    }

    public void setMatriculaId(Long matriculaId) {
        this.matriculaId = matriculaId;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public boolean isSolicitarReembolso() {
        return solicitarReembolso;
    }

    public void setSolicitarReembolso(boolean solicitarReembolso) {
        this.solicitarReembolso = solicitarReembolso;
    }
}

