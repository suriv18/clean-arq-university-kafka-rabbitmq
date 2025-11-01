package org.softprimesolutions.cleanarquniversity.application.dto.response;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO de respuesta para Facultad
 * Incluye sus carreras como DTOs anidados
 */
public class FacultadResponse {

    private Long id;
    private String nombre;
    private String descripcion;
    private String ubicacion;
    private String decano;
    private LocalDateTime fechaRegistro;
    private boolean activo;
    private List<CarreraDTO> carreras;

    public FacultadResponse() {
        this.carreras = new ArrayList<>();
    }

    /**
     * DTO anidado para Carrera
     * Solo incluye datos básicos para evitar respuestas muy grandes
     */
    public static class CarreraDTO {
        private Long id;
        private String nombre;
        private String descripcion;
        private int duracionSemestres;
        private String tituloOtorgado;
        private boolean activo;

        public CarreraDTO() {
        }

        // Getters y Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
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

        public int getDuracionSemestres() {
            return duracionSemestres;
        }

        public void setDuracionSemestres(int duracionSemestres) {
            this.duracionSemestres = duracionSemestres;
        }

        public String getTituloOtorgado() {
            return tituloOtorgado;
        }

        public void setTituloOtorgado(String tituloOtorgado) {
            this.tituloOtorgado = tituloOtorgado;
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

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getDecano() {
        return decano;
    }

    public void setDecano(String decano) {
        this.decano = decano;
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

    public List<CarreraDTO> getCarreras() {
        return carreras;
    }

    public void setCarreras(List<CarreraDTO> carreras) {
        this.carreras = carreras;
    }
}

