package org.softprimesolutions.cleanarquniversity.domain.entity;

import java.time.LocalDateTime;

/**
 * Aggregate Root: Carrera
 * Representa una carrera profesional dentro de una facultad
 *
 * NOTA ARQUITECTURA: Aunque en DDD puro podría ser parte del agregado Facultad,
 * se trata como Aggregate Root independiente para adaptarse a la realidad de la BD:
 * - Tiene tabla propia con PK independiente (carrera_id)
 * - FK a Facultad con ON DELETE RESTRICT (ciclo de vida independiente)
 * - Se consulta y modifica independientemente en muchos casos
 *
 * Esta es una decisión pragmática que balancea purismo DDD con realidad de la BD.
 */
public class Carrera extends BaseEntity<Long> implements AggregateRoot {

    private Long facultadId;  // FK a Facultad (otro agregado)
    private String nombre;
    private String descripcion;
    private int duracionSemestres;
    private String tituloOtorgado;
    private LocalDateTime fechaRegistro;
    private boolean activo;

    private Carrera() {
        this.fechaRegistro = LocalDateTime.now();
        this.activo = true;
    }

    public static Carrera crear(
            Long facultadId,
            String nombre,
            int duracionSemestres,
            String tituloOtorgado) {

        Carrera carrera = new Carrera();
        carrera.validarFacultadId(facultadId);
        carrera.validarNombre(nombre);
        carrera.validarDuracion(duracionSemestres);
        carrera.validarTitulo(tituloOtorgado);

        carrera.facultadId = facultadId;
        carrera.nombre = nombre;
        carrera.duracionSemestres = duracionSemestres;
        carrera.tituloOtorgado = tituloOtorgado;

        return carrera;
    }

    public void actualizarDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void desactivar() {
        this.activo = false;
    }

    public void activar() {
        this.activo = true;
    }

    private void validarFacultadId(Long facultadId) {
        if (facultadId == null) {
            throw new IllegalArgumentException("El ID de la facultad es obligatorio");
        }
    }


    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la carrera es obligatorio");
        }
        if (nombre.length() > 100) {
            throw new IllegalArgumentException("El nombre no puede exceder 100 caracteres");
        }
    }

    private void validarDuracion(int duracion) {
        if (duracion <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor a 0");
        }
        if (duracion > 12) {
            throw new IllegalArgumentException("La duración no puede exceder 12 semestres");
        }
    }

    private void validarTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título otorgado es obligatorio");
        }
    }

    // Getters
    public Long getFacultadId() {
        return facultadId;
    }


    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getDuracionSemestres() {
        return duracionSemestres;
    }

    public String getTituloOtorgado() {
        return tituloOtorgado;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public boolean isActivo() {
        return activo;
    }
}

