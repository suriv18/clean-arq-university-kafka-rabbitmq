package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para buscar matrículas de un estudiante
 * Permite obtener el historial académico
 */
public class BuscarMatriculasEstudianteQuery {

    private Long estudianteId;
    private String periodoAcademico;
    private String estado;  // PENDIENTE, PAGADO, COMPLETADO, ANULADO
    private Boolean soloActivas;  // Excluir anuladas
    private Boolean conCalificacion;  // Solo matrículas con calificación

    public BuscarMatriculasEstudianteQuery() {
        this.soloActivas = true;  // Default: solo activas
    }

    public BuscarMatriculasEstudianteQuery(Long estudianteId) {
        this();
        this.estudianteId = estudianteId;
    }

    // Getters y Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getPeriodoAcademico() {
        return periodoAcademico;
    }

    public void setPeriodoAcademico(String periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Boolean getSoloActivas() {
        return soloActivas;
    }

    public void setSoloActivas(Boolean soloActivas) {
        this.soloActivas = soloActivas;
    }

    public Boolean getConCalificacion() {
        return conCalificacion;
    }

    public void setConCalificacion(Boolean conCalificacion) {
        this.conCalificacion = conCalificacion;
    }
}

