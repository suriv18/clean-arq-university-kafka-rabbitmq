package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para buscar secciones disponibles
 * Usado típicamente para el proceso de matrícula
 */
public class BuscarSeccionesDisponiblesQuery {

    private Long cursoId;
    private String periodoAcademico;  // "2024-1", "2024-2", etc.
    private Boolean soloConCapacidad;  // Solo secciones con espacio disponible
    private Long profesorId;
    private String dias;  // Filtrar por días de la semana

    public BuscarSeccionesDisponiblesQuery() {
        this.soloConCapacidad = true;  // Default: solo con capacidad
    }

    // Getters y Setters
    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public String getPeriodoAcademico() {
        return periodoAcademico;
    }

    public void setPeriodoAcademico(String periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    public Boolean getSoloConCapacidad() {
        return soloConCapacidad;
    }

    public void setSoloConCapacidad(Boolean soloConCapacidad) {
        this.soloConCapacidad = soloConCapacidad;
    }

    public Long getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(Long profesorId) {
        this.profesorId = profesorId;
    }

    public String getDias() {
        return dias;
    }

    public void setDias(String dias) {
        this.dias = dias;
    }
}

