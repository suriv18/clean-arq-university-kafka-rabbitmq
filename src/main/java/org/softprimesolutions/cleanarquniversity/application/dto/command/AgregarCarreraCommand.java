package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * DTO de comando para agregar una carrera a una facultad existente
 */
public class AgregarCarreraCommand {

    private Long facultadId;
    private String nombre;
    private String descripcion;
    private int duracionSemestres;
    private String tituloOtorgado;

    public AgregarCarreraCommand() {
    }

    public AgregarCarreraCommand(Long facultadId, String nombre,
                                 int duracionSemestres, String tituloOtorgado) {
        this.facultadId = facultadId;
        this.nombre = nombre;
        this.duracionSemestres = duracionSemestres;
        this.tituloOtorgado = tituloOtorgado;
    }

    // Getters y Setters
    public Long getFacultadId() {
        return facultadId;
    }

    public void setFacultadId(Long facultadId) {
        this.facultadId = facultadId;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getDuracionSemestres() {
        return duracionSemestres;
    }

    public void setDuracionSemestres(int duracionSemestres) {
        this.duracionSemestres = duracionSemestres;
    }

    public String getTituloOtorgado() {
        return tituloOtorgado;
    }

    public void setTituloOtorgado(String tituloOtorgado) {
        this.tituloOtorgado = tituloOtorgado;
    }
}

