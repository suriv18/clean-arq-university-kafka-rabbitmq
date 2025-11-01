package org.softprimesolutions.cleanarquniversity.domain.entity;

import java.time.LocalDateTime;

/**
 * Aggregate Root: Facultad
 * Representa una facultad académica de la universidad
 *
 * NOTA ARQUITECTURA: En DDD puro, Facultad gestionaría sus carreras como entidades hijas.
 * Sin embargo, para adaptarse a la BD existente donde Carrera tiene tabla propia con PK
 * independiente, las carreras se consultan a través de CarreraRepository.buscarPorFacultadId().
 *
 * Esta es una decisión pragmática que favorece:
 * - Mejor performance (lazy loading de carreras)
 * - Alineación con la estructura de la BD
 * - Queries más simples
 */
public class Facultad extends BaseEntity<Long> implements AggregateRoot {

    private String nombre;
    private String descripcion;
    private String ubicacion;
    private String decano;
    // NO tiene List<Carrera> carreras - se consultan via CarreraRepository
    private LocalDateTime fechaRegistro;
    private boolean activo;

    private Facultad() {
        this.fechaRegistro = LocalDateTime.now();
        this.activo = true;
    }

    public static Facultad crear(String nombre, String decano) {
        Facultad facultad = new Facultad();
        facultad.validarNombre(nombre);
        facultad.validarDecano(decano);

        facultad.nombre = nombre;
        facultad.decano = decano;

        return facultad;
    }

    public void actualizarInformacion(String descripcion, String ubicacion) {
        this.descripcion = descripcion;
        this.ubicacion = ubicacion;
    }

    public void cambiarDecano(String nuevoDecano) {
        validarDecano(nuevoDecano);
        this.decano = nuevoDecano;
    }

    public void desactivar() {
        this.activo = false;
    }

    public void activar() {
        this.activo = true;
    }


    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la facultad es obligatorio");
        }
        if (nombre.length() > 100) {
            throw new IllegalArgumentException("El nombre no puede exceder 100 caracteres");
        }
    }

    private void validarDecano(String decano) {
        if (decano == null || decano.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del decano es obligatorio");
        }
    }

    // Getters

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public String getDecano() {
        return decano;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public boolean isActivo() {
        return activo;
    }
}

