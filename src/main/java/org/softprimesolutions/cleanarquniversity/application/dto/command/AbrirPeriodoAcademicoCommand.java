package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * DTO de comando para abrir un periodo académico
 */
public class AbrirPeriodoAcademicoCommand {

    private String periodo;

    public AbrirPeriodoAcademicoCommand() {
    }

    public AbrirPeriodoAcademicoCommand(String periodo) {
        this.periodo = periodo;
    }

    // Getters y Setters
    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }
}