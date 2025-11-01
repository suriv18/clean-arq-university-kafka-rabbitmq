package org.softprimesolutions.cleanarquniversity.application.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de respuesta para Calificacion
 */
public class CalificacionResponse {

    private Long id;
    private BigDecimal nota;
    private String observacion;
    private LocalDateTime fechaRegistro;
    private Boolean aprobado;
    private String calificacionCualitativa; // EXCELENTE, BUENO, APROBADO, DESAPROBADO

    // Constructors
    public CalificacionResponse() {
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Boolean getAprobado() {
        return aprobado;
    }

    public void setAprobado(Boolean aprobado) {
        this.aprobado = aprobado;
    }

    public String getCalificacionCualitativa() {
        return calificacionCualitativa;
    }

    public void setCalificacionCualitativa(String calificacionCualitativa) {
        this.calificacionCualitativa = calificacionCualitativa;
    }
}


