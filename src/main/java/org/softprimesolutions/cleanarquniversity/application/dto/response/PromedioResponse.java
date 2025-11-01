package org.softprimesolutions.cleanarquniversity.application.dto.response;

import java.math.BigDecimal;

/**
 * DTO de respuesta para el cálculo de promedio ponderado
 */
public class PromedioResponse {

    private Long estudianteId;
    private String nombreEstudiante;
    private BigDecimal promedioPonderado;
    private Integer cursosAprobados;
    private Integer cursosDesaprobados;
    private Integer creditosAcumulados;
    private Boolean enRiesgoAcademico;
    private String observaciones;

    // Constructors
    public PromedioResponse() {
    }

    // Getters and Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public BigDecimal getPromedioPonderado() {
        return promedioPonderado;
    }

    public void setPromedioPonderado(BigDecimal promedioPonderado) {
        this.promedioPonderado = promedioPonderado;
    }

    public Integer getCursosAprobados() {
        return cursosAprobados;
    }

    public void setCursosAprobados(Integer cursosAprobados) {
        this.cursosAprobados = cursosAprobados;
    }

    public Integer getCursosDesaprobados() {
        return cursosDesaprobados;
    }

    public void setCursosDesaprobados(Integer cursosDesaprobados) {
        this.cursosDesaprobados = cursosDesaprobados;
    }

    public Integer getCreditosAcumulados() {
        return creditosAcumulados;
    }

    public void setCreditosAcumulados(Integer creditosAcumulados) {
        this.creditosAcumulados = creditosAcumulados;
    }

    public Boolean getEnRiesgoAcademico() {
        return enRiesgoAcademico;
    }

    public void setEnRiesgoAcademico(Boolean enRiesgoAcademico) {
        this.enRiesgoAcademico = enRiesgoAcademico;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}

