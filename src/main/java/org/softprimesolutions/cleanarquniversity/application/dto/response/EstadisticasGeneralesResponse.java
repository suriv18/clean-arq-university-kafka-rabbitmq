package org.softprimesolutions.cleanarquniversity.application.dto.response;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO de respuesta para estadísticas generales del sistema
 */
public class EstadisticasGeneralesResponse {

    private String periodoAcademico;
    private int totalEstudiantes;
    private int estudiantesActivos;
    private int totalProfesores;
    private int profesoresActivos;
    private int totalCursos;
    private int seccionesActivas;
    private int matriculasActivas;
    private int matriculasPendientes;
    private int matriculasPagadas;
    private BigDecimal totalRecaudado;
    private String moneda;
    private List<EstadisticaFacultad> estadisticasPorFacultad;

    public EstadisticasGeneralesResponse() {
        this.estadisticasPorFacultad = new ArrayList<>();
        this.moneda = "PEN";
    }

    /**
     * DTO anidado para estadísticas por facultad
     */
    public static class EstadisticaFacultad {
        private String nombreFacultad;
        private int totalCarreras;
        private int totalEstudiantes;
        private int seccionesActivas;

        public EstadisticaFacultad() {
        }

        // Getters y Setters
        public String getNombreFacultad() {
            return nombreFacultad;
        }

        public void setNombreFacultad(String nombreFacultad) {
            this.nombreFacultad = nombreFacultad;
        }

        public int getTotalCarreras() {
            return totalCarreras;
        }

        public void setTotalCarreras(int totalCarreras) {
            this.totalCarreras = totalCarreras;
        }

        public int getTotalEstudiantes() {
            return totalEstudiantes;
        }

        public void setTotalEstudiantes(int totalEstudiantes) {
            this.totalEstudiantes = totalEstudiantes;
        }

        public int getSeccionesActivas() {
            return seccionesActivas;
        }

        public void setSeccionesActivas(int seccionesActivas) {
            this.seccionesActivas = seccionesActivas;
        }
    }

    // Getters y Setters
    public String getPeriodoAcademico() {
        return periodoAcademico;
    }

    public void setPeriodoAcademico(String periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    public int getTotalEstudiantes() {
        return totalEstudiantes;
    }

    public void setTotalEstudiantes(int totalEstudiantes) {
        this.totalEstudiantes = totalEstudiantes;
    }

    public int getEstudiantesActivos() {
        return estudiantesActivos;
    }

    public void setEstudiantesActivos(int estudiantesActivos) {
        this.estudiantesActivos = estudiantesActivos;
    }

    public int getTotalProfesores() {
        return totalProfesores;
    }

    public void setTotalProfesores(int totalProfesores) {
        this.totalProfesores = totalProfesores;
    }

    public int getProfesoresActivos() {
        return profesoresActivos;
    }

    public void setProfesoresActivos(int profesoresActivos) {
        this.profesoresActivos = profesoresActivos;
    }

    public int getTotalCursos() {
        return totalCursos;
    }

    public void setTotalCursos(int totalCursos) {
        this.totalCursos = totalCursos;
    }

    public int getSeccionesActivas() {
        return seccionesActivas;
    }

    public void setSeccionesActivas(int seccionesActivas) {
        this.seccionesActivas = seccionesActivas;
    }

    public int getMatriculasActivas() {
        return matriculasActivas;
    }

    public void setMatriculasActivas(int matriculasActivas) {
        this.matriculasActivas = matriculasActivas;
    }

    public int getMatriculasPendientes() {
        return matriculasPendientes;
    }

    public void setMatriculasPendientes(int matriculasPendientes) {
        this.matriculasPendientes = matriculasPendientes;
    }

    public int getMatriculasPagadas() {
        return matriculasPagadas;
    }

    public void setMatriculasPagadas(int matriculasPagadas) {
        this.matriculasPagadas = matriculasPagadas;
    }

    public BigDecimal getTotalRecaudado() {
        return totalRecaudado;
    }

    public void setTotalRecaudado(BigDecimal totalRecaudado) {
        this.totalRecaudado = totalRecaudado;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public List<EstadisticaFacultad> getEstadisticasPorFacultad() {
        return estadisticasPorFacultad;
    }

    public void setEstadisticasPorFacultad(List<EstadisticaFacultad> estadisticasPorFacultad) {
        this.estadisticasPorFacultad = estadisticasPorFacultad;
    }
}

