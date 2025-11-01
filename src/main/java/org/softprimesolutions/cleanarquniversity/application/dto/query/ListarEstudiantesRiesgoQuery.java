package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para listar estudiantes en riesgo académico
 */
public class ListarEstudiantesRiesgoQuery {

    private Long carreraId;
    private String periodoAcademico;
    private Double promedioMaximo;  // Por defecto 10.5

    public ListarEstudiantesRiesgoQuery() {
        this.promedioMaximo = 10.5;
    }

    // Getters and Setters
    public Long getCarreraId() {
        return carreraId;
    }

    public void setCarreraId(Long carreraId) {
        this.carreraId = carreraId;
    }

    public String getPeriodoAcademico() {
        return periodoAcademico;
    }

    public void setPeriodoAcademico(String periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    public Double getPromedioMaximo() {
        return promedioMaximo;
    }

    public void setPromedioMaximo(Double promedioMaximo) {
        this.promedioMaximo = promedioMaximo;
    }
}


