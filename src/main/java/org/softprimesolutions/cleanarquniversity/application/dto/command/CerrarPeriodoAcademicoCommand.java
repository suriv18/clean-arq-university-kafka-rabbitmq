package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * DTO de comando para cerrar un periodo académico
 */
public class CerrarPeriodoAcademicoCommand {

    private String periodo;

    public CerrarPeriodoAcademicoCommand() {
    }

    public CerrarPeriodoAcademicoCommand(String periodo) {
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

