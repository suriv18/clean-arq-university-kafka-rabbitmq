package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.util.ArrayList;
import java.util.List;

/**
 * DTO de comando para crear una Facultad
 * Puede incluir opcionalmente carreras para crear en la misma operación
 */
public class CrearFacultadCommand {

    private String nombre;
    private String descripcion;
    private String ubicacion;
    private String decano;
    private List<CarreraDTO> carreras;

    public CrearFacultadCommand() {
        this.carreras = new ArrayList<>();
    }

    public CrearFacultadCommand(String nombre, String decano) {
        this();
        this.nombre = nombre;
        this.decano = decano;
    }

    // DTO interno para carreras
    public static class CarreraDTO {
        private String nombre;
        private String descripcion;
        private int duracionSemestres;
        private String tituloOtorgado;

        public CarreraDTO() {
        }

        public CarreraDTO(String nombre, int duracionSemestres, String tituloOtorgado) {
            this.nombre = nombre;
            this.duracionSemestres = duracionSemestres;
            this.tituloOtorgado = tituloOtorgado;
        }

        // Getters y Setters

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
    }

    // Getters y Setters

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

    public List<CarreraDTO> getCarreras() {
        return carreras;
    }

    public void setCarreras(List<CarreraDTO> carreras) {
        this.carreras = carreras;
    }
}

