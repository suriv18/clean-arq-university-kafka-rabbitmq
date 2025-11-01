package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para reportes y estadísticas
 */
public class ReporteEstadisticasQuery {

    private String periodoAcademico;
    private Long facultadId;
    private Long carreraId;
    private String tipoReporte;  // MATRICULAS, PAGOS, CALIFICACIONES, etc.

    public ReporteEstadisticasQuery() {
    }

    // Getters y Setters
    public String getPeriodoAcademico() {
        return periodoAcademico;
    }

    public void setPeriodoAcademico(String periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    public Long getFacultadId() {
        return facultadId;
    }

    public void setFacultadId(Long facultadId) {
        this.facultadId = facultadId;
    }

    public Long getCarreraId() {
        return carreraId;
    }

    public void setCarreraId(Long carreraId) {
        this.carreraId = carreraId;
    }

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }
}

