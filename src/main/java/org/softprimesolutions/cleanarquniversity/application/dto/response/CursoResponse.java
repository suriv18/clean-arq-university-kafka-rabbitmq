package org.softprimesolutions.cleanarquniversity.application.dto.response;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO de respuesta para Curso
 * Incluye sus secciones como DTOs anidados
 */
public class CursoResponse {

    private Long id;
    private Long carreraId;
    private String nombreCarrera;  // Denormalizado para facilitar visualización
    private String codigo;
    private String nombre;
    private String descripcion;
    private int creditos;
    private int nivelSemestre;
    private List<Long> prerequisitosIds;
    private List<String> prerequisitosNombres;  // Denormalizado
    private LocalDateTime fechaRegistro;
    private boolean activo;
    private List<SeccionDTO> secciones;

    public CursoResponse() {
        this.prerequisitosIds = new ArrayList<>();
        this.prerequisitosNombres = new ArrayList<>();
        this.secciones = new ArrayList<>();
    }

    /**
     * DTO anidado para Seccion
     */
    public static class SeccionDTO {
        private Long id;
        private Long profesorId;
        private String nombreProfesor;  // Denormalizado
        private String codigo;
        private int capacidadMaxima;
        private int matriculados;
        private int disponibles;  // Calculado
        private String aula;
        private String horario;
        private String dias;
        private String periodoAcademico;  // "2024-1", "2024-2", etc.
        private boolean activo;

        public SeccionDTO() {
        }

        // Getters y Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getProfesorId() {
            return profesorId;
        }

        public void setProfesorId(Long profesorId) {
            this.profesorId = profesorId;
        }

        public String getNombreProfesor() {
            return nombreProfesor;
        }

        public void setNombreProfesor(String nombreProfesor) {
            this.nombreProfesor = nombreProfesor;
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

        public int getMatriculados() {
            return matriculados;
        }

        public void setMatriculados(int matriculados) {
            this.matriculados = matriculados;
        }

        public int getDisponibles() {
            return disponibles;
        }

        public void setDisponibles(int disponibles) {
            this.disponibles = disponibles;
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

        public String getPeriodoAcademico() {
            return periodoAcademico;
        }

        public void setPeriodoAcademico(String periodoAcademico) {
            this.periodoAcademico = periodoAcademico;
        }

        public boolean isActivo() {
            return activo;
        }

        public void setActivo(boolean activo) {
            this.activo = activo;
        }
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCarreraId() {
        return carreraId;
    }

    public void setCarreraId(Long carreraId) {
        this.carreraId = carreraId;
    }

    public String getNombreCarrera() {
        return nombreCarrera;
    }

    public void setNombreCarrera(String nombreCarrera) {
        this.nombreCarrera = nombreCarrera;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public int getNivelSemestre() {
        return nivelSemestre;
    }

    public void setNivelSemestre(int nivelSemestre) {
        this.nivelSemestre = nivelSemestre;
    }

    public List<Long> getPrerequisitosIds() {
        return prerequisitosIds;
    }

    public void setPrerequisitosIds(List<Long> prerequisitosIds) {
        this.prerequisitosIds = prerequisitosIds;
    }

    public List<String> getPrerequisitosNombres() {
        return prerequisitosNombres;
    }

    public void setPrerequisitosNombres(List<String> prerequisitosNombres) {
        this.prerequisitosNombres = prerequisitosNombres;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<SeccionDTO> getSecciones() {
        return secciones;
    }

    public void setSecciones(List<SeccionDTO> secciones) {
        this.secciones = secciones;
    }
}

