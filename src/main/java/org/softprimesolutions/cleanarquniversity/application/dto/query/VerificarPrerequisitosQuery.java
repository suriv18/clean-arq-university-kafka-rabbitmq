package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para verificar prerequisitos de un curso
 */
public class VerificarPrerequisitosQuery {

    private Long estudianteId;
    private Long cursoId;

    public VerificarPrerequisitosQuery() {
    }

    // Getters and Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }
}

