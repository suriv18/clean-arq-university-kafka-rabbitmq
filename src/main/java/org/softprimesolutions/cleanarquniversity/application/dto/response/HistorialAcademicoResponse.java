package org.softprimesolutions.cleanarquniversity.application.dto.response;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO de respuesta para el historial académico de un estudiante
 */
public class HistorialAcademicoResponse {

    private Long estudianteId;
    private String nombreEstudiante;
    private String carrera;
    private BigDecimal promedioPonderado;
    private Integer creditosAcumulados;
    private Boolean enRiesgoAcademico;
    private List<CursoHistorialResponse> cursosAprobados;
    private List<CursoHistorialResponse> cursosDesaprobados;
    private List<CursoHistorialResponse> cursosPendientes;

    // Constructors
    public HistorialAcademicoResponse() {
    }

    // Getters and Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public BigDecimal getPromedioPonderado() {
        return promedioPonderado;
    }

    public void setPromedioPonderado(BigDecimal promedioPonderado) {
        this.promedioPonderado = promedioPonderado;
    }

    public Integer getCreditosAcumulados() {
        return creditosAcumulados;
    }

    public void setCreditosAcumulados(Integer creditosAcumulados) {
        this.creditosAcumulados = creditosAcumulados;
    }

    public Boolean getEnRiesgoAcademico() {
        return enRiesgoAcademico;
    }

    public void setEnRiesgoAcademico(Boolean enRiesgoAcademico) {
        this.enRiesgoAcademico = enRiesgoAcademico;
    }

    public List<CursoHistorialResponse> getCursosAprobados() {
        return cursosAprobados;
    }

    public void setCursosAprobados(List<CursoHistorialResponse> cursosAprobados) {
        this.cursosAprobados = cursosAprobados;
    }

    public List<CursoHistorialResponse> getCursosDesaprobados() {
        return cursosDesaprobados;
    }

    public void setCursosDesaprobados(List<CursoHistorialResponse> cursosDesaprobados) {
        this.cursosDesaprobados = cursosDesaprobados;
    }

    public List<CursoHistorialResponse> getCursosPendientes() {
        return cursosPendientes;
    }

    public void setCursosPendientes(List<CursoHistorialResponse> cursosPendientes) {
        this.cursosPendientes = cursosPendientes;
    }

    /**
     * DTO interno para cursos en el historial
     */
    public static class CursoHistorialResponse {
        private String codigo;
        private String nombre;
        private Integer creditos;
        private String periodoAcademico;
        private BigDecimal nota;
        private String estado; // APROBADO, DESAPROBADO, EN_CURSO

        // Getters and Setters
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

        public Integer getCreditos() {
            return creditos;
        }

        public void setCreditos(Integer creditos) {
            this.creditos = creditos;
        }

        public String getPeriodoAcademico() {
            return periodoAcademico;
        }

        public void setPeriodoAcademico(String periodoAcademico) {
            this.periodoAcademico = periodoAcademico;
        }

        public BigDecimal getNota() {
            return nota;
        }

        public void setNota(BigDecimal nota) {
            this.nota = nota;
        }

        public String getEstado() {
            return estado;
        }

        public void setEstado(String estado) {
            this.estado = estado;
        }
    }
}