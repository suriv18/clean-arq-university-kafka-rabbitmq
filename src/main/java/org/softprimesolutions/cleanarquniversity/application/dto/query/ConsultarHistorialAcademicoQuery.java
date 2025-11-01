package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de query para consultar el historial académico de un estudiante
 */
public class ConsultarHistorialAcademicoQuery {

    private Long estudianteId;
    private String periodoDesde;  // "2023-1"
    private String periodoHasta;  // "2024-2"
    private Boolean soloAprobados;
    private Boolean soloDesaprobados;

    public ConsultarHistorialAcademicoQuery() {
    }

    // Getters and Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getPeriodoDesde() {
        return periodoDesde;
    }

    public void setPeriodoDesde(String periodoDesde) {
        this.periodoDesde = periodoDesde;
    }

    public String getPeriodoHasta() {
        return periodoHasta;
    }

    public void setPeriodoHasta(String periodoHasta) {
        this.periodoHasta = periodoHasta;
    }

    public Boolean getSoloAprobados() {
        return soloAprobados;
    }

    public void setSoloAprobados(Boolean soloAprobados) {
        this.soloAprobados = soloAprobados;
    }

    public Boolean getSoloDesaprobados() {
        return soloDesaprobados;
    }

    public void setSoloDesaprobados(Boolean soloDesaprobados) {
        this.soloDesaprobados = soloDesaprobados;
    }
}

