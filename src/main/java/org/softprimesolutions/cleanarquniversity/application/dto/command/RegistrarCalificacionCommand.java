package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.math.BigDecimal;

/**
 * DTO de comando para registrar o actualizar la calificación de una matrícula
 */
public class RegistrarCalificacionCommand {

    private Long matriculaId;
    private BigDecimal nota;  // Nota vigesimal (0-20)
    private String observacion;

    public RegistrarCalificacionCommand() {
    }

    public RegistrarCalificacionCommand(Long matriculaId, BigDecimal nota) {
        this.matriculaId = matriculaId;
        this.nota = nota;
    }

    // Constructor con double para facilidad de uso
    public RegistrarCalificacionCommand(Long matriculaId, double nota) {
        this(matriculaId, BigDecimal.valueOf(nota));
    }

    // Getters y Setters
    public Long getMatriculaId() {
        return matriculaId;
    }

    public void setMatriculaId(Long matriculaId) {
        this.matriculaId = matriculaId;
    }

    public BigDecimal getNota() {
        return nota;
    }

    public void setNota(BigDecimal nota) {
        this.nota = nota;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}

