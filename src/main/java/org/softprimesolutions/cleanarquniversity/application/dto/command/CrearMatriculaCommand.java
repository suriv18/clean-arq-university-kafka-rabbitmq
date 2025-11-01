package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.math.BigDecimal;

/**
 * DTO de comando para crear una matrícula
 */
public class CrearMatriculaCommand {

    private Long estudianteId;
    private Long seccionId;
    private BigDecimal costo;

    public CrearMatriculaCommand() {
    }

    public CrearMatriculaCommand(Long estudianteId, Long seccionId, BigDecimal costo) {
        this.estudianteId = estudianteId;
        this.seccionId = seccionId;
        this.costo = costo;
    }

    // Getters y Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public Long getSeccionId() {
        return seccionId;
    }

    public void setSeccionId(Long seccionId) {
        this.seccionId = seccionId;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }
}

