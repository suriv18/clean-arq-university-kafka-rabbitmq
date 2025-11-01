package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para buscar profesores
 */
public class BuscarProfesorQuery {

    private String especialidad;
    private Boolean activo;
    private String nombre;
    private String apellido;

    public BuscarProfesorQuery() {
    }

    // Getters and Setters
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
}