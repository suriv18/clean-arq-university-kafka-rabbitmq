package org.softprimesolutions.cleanarquniversity.application.dto.response;

import java.util.List;

/**
 * DTO de respuesta para verificación de prerequisitos
 */
public class VerificacionPrerequisitosResponse {

    private Long estudianteId;
    private Long cursoId;
    private String nombreCurso;
    private Boolean cumplePrerequisitos;
    private List<PrerequisitoCursoResponse> prerequisitos;
    private String mensaje;

    // Constructors
    public VerificacionPrerequisitosResponse() {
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

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public Boolean getCumplePrerequisitos() {
        return cumplePrerequisitos;
    }

    public void setCumplePrerequisitos(Boolean cumplePrerequisitos) {
        this.cumplePrerequisitos = cumplePrerequisitos;
    }

    public List<PrerequisitoCursoResponse> getPrerequisitos() {
        return prerequisitos;
    }

    public void setPrerequisitos(List<PrerequisitoCursoResponse> prerequisitos) {
        this.prerequisitos = prerequisitos;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    /**
     * DTO interno para prerequisitos
     */
    public static class PrerequisitoCursoResponse {
        private Long cursoId;
        private String codigo;
        private String nombre;
        private Boolean aprobado;

        // Getters and Setters
        public Long getCursoId() {
            return cursoId;
        }

        public void setCursoId(Long cursoId) {
            this.cursoId = cursoId;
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

        public Boolean getAprobado() {
            return aprobado;
        }

        public void setAprobado(Boolean aprobado) {
            this.aprobado = aprobado;
        }
    }
}


