package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para buscar secciones de un profesor
 */
public class BuscarSeccionesProfesorQuery {

    private Long profesorId;
    private String periodoAcademico;
    private Boolean activo;

    public BuscarSeccionesProfesorQuery() {
    }

    // Getters and Setters
    public Long getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(Long profesorId) {
        this.profesorId = profesorId;
    }

    public String getPeriodoAcademico() {
        return periodoAcademico;
    }

    public void setPeriodoAcademico(String periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}

