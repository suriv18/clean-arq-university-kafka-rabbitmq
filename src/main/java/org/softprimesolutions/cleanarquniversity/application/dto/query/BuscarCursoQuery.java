package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para buscar cursos
 * Permite filtrar por múltiples criterios
 */
public class BuscarCursoQuery {

    private Long carreraId;
    private String codigo;
    private String nombre;
    private Integer nivelSemestre;
    private Boolean activo;
    private Boolean conSecciones;  // Solo cursos que tengan secciones

    public BuscarCursoQuery() {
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

    public Integer getNivelSemestre() {
        return nivelSemestre;
    }

    public void setNivelSemestre(Integer nivelSemestre) {
        this.nivelSemestre = nivelSemestre;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Boolean getConSecciones() {
        return conSecciones;
    }

    public void setConSecciones(Boolean conSecciones) {
        this.conSecciones = conSecciones;
    }
}

