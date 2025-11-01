package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para listar matrículas de una sección
 * Útil para profesores que quieren ver sus estudiantes matriculados
 */
public class ListarMatriculasSeccionQuery {

    private Long seccionId;
    private String estado;  // PENDIENTE, PAGADO, COMPLETADO, ANULADO
    private Boolean incluirCalificaciones;

    public ListarMatriculasSeccionQuery() {
        this.incluirCalificaciones = false;
    }

    // Getters and Setters
    public Long getSeccionId() {
        return seccionId;
    }

    public void setSeccionId(Long seccionId) {
        this.seccionId = seccionId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Boolean getIncluirCalificaciones() {
        return incluirCalificaciones;
    }

    public void setIncluirCalificaciones(Boolean incluirCalificaciones) {
        this.incluirCalificaciones = incluirCalificaciones;
    }
}

