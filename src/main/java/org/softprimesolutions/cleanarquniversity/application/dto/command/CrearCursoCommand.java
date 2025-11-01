package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * DTO de comando para crear un curso
 */
public class CrearCursoCommand {

    private Long carreraId;
    private String codigo;
    private String nombre;
    private String descripcion;
    private int creditos;
    private int nivelSemestre;

    public CrearCursoCommand() {
    }

    public CrearCursoCommand(
            Long carreraId,
            String codigo,
            String nombre,
            int creditos,
            int nivelSemestre) {
        this.carreraId = carreraId;
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.nivelSemestre = nivelSemestre;
    }

    // Getters y Setters
    public Long getCarreraId() {
        return carreraId;
    }

    public void setCarreraId(Long carreraId) {
        this.carreraId = carreraId;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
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

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public int getNivelSemestre() {
        return nivelSemestre;
    }

    public void setNivelSemestre(int nivelSemestre) {
        this.nivelSemestre = nivelSemestre;
    }
}

