package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * DTO de comando para anular una matrícula
 */
public class AnularMatriculaCommand {

    private Long matriculaId;
    private String motivo;  // Razón de la anulación
    private String usuarioAnula;  // Usuario que realiza la anulación

    public AnularMatriculaCommand() {
    }

    public AnularMatriculaCommand(Long matriculaId, String motivo) {
        this.matriculaId = matriculaId;
        this.motivo = motivo;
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

    public String getUsuarioAnula() {
        return usuarioAnula;
    }

    public void setUsuarioAnula(String usuarioAnula) {
        this.usuarioAnula = usuarioAnula;
    }
}

