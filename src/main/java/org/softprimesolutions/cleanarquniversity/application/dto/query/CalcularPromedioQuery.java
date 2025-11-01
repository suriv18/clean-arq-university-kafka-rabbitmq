package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para calcular el promedio ponderado de un estudiante
 */
public class CalcularPromedioQuery {

    private Long estudianteId;
    private String periodoDesde;
    private String periodoHasta;
    private Boolean incluirRiesgoAcademico;

    public CalcularPromedioQuery() {
        this.incluirRiesgoAcademico = true;
    }

    // Getters and Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getPeriodoDesde() {
        return periodoDesde;
    }

    public void setPeriodoDesde(String periodoDesde) {
        this.periodoDesde = periodoDesde;
    }

    public String getPeriodoHasta() {
        return periodoHasta;
    }

    public void setPeriodoHasta(String periodoHasta) {
        this.periodoHasta = periodoHasta;
    }

    public Boolean getIncluirRiesgoAcademico() {
        return incluirRiesgoAcademico;
    }

    public void setIncluirRiesgoAcademico(Boolean incluirRiesgoAcademico) {
        this.incluirRiesgoAcademico = incluirRiesgoAcademico;
    }
}

