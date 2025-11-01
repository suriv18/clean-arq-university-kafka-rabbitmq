package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * DTO de comando para reasignar todas las secciones de un profesor a otro
 */
public class ReasignarSeccionesProfesorCommand {

    private Long profesorActualId;
    private Long nuevoProfesorId;
    private String periodo;

    public ReasignarSeccionesProfesorCommand() {
    }

    public ReasignarSeccionesProfesorCommand(Long profesorActualId, Long nuevoProfesorId, String periodo) {
        this.profesorActualId = profesorActualId;
        this.nuevoProfesorId = nuevoProfesorId;
        this.periodo = periodo;
    }

    // Getters y Setters
    public Long getProfesorActualId() {
        return profesorActualId;
    }

    public void setProfesorActualId(Long profesorActualId) {
        this.profesorActualId = profesorActualId;
    }

    public Long getNuevoProfesorId() {
        return nuevoProfesorId;
    }

    public void setNuevoProfesorId(Long nuevoProfesorId) {
        this.nuevoProfesorId = nuevoProfesorId;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }
}


