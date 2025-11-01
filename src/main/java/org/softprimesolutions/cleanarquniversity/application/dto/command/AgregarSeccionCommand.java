package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * DTO de comando para agregar una sección a un curso existente
 */
public class AgregarSeccionCommand {

    private Long cursoId;
    private Long profesorId;
    private String codigo;
    private int capacidadMaxima;
    private String aula;
    private String horario;
    private String dias;

    // Periodo académico
    private String anio;
    private String semestre;

    // Fechas
    private String fechaInicio;  // ISO format: yyyy-MM-dd
    private String fechaFin;     // ISO format: yyyy-MM-dd

    public AgregarSeccionCommand() {
    }

    public AgregarSeccionCommand(Long cursoId, Long profesorId, String codigo,
                                 int capacidadMaxima, String anio, String semestre) {
        this.cursoId = cursoId;
        this.profesorId = profesorId;
        this.codigo = codigo;
        this.capacidadMaxima = capacidadMaxima;
        this.anio = anio;
        this.semestre = semestre;
    }

    // Getters y Setters
    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public Long getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(Long profesorId) {
        this.profesorId = profesorId;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public String getAula() {
        return aula;
    }

    public void setAula(String aula) {
        this.aula = aula;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getDias() {
        return dias;
    }

    public void setDias(String dias) {
        this.dias = dias;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }
}

