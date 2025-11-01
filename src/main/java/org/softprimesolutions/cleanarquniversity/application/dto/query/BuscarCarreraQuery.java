package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para buscar carreras
 */
public class BuscarCarreraQuery {

    private Long facultadId;
    private Boolean activo;
    private String nombre;

    public BuscarCarreraQuery() {
    }

    // Getters and Setters
    public Long getFacultadId() {
        return facultadId;
    }

    public void setFacultadId(Long facultadId) {
        this.facultadId = facultadId;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

