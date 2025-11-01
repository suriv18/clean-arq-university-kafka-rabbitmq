package org.softprimesolutions.cleanarquniversity.domain.entity;

import org.softprimesolutions.cleanarquniversity.domain.valueobject.PeriodoAcademico;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Aggregate Root: Seccion
 * Representa una sección específica de un curso en un periodo académico
 *
 * NOTA ARQUITECTURA: Aunque en DDD puro podría ser parte del agregado Curso,
 * se trata como Aggregate Root independiente para adaptarse a la realidad de la BD:
 * - Tiene tabla propia con PK independiente (seccion_id)
 * - FK a Curso con ON DELETE RESTRICT (ciclo de vida independiente)
 * - Se consulta y modifica independientemente (matrículas, horarios, etc.)
 *
 * Esta es una decisión pragmática que balancea purismo DDD con realidad de la BD.
 */
public class Seccion extends BaseEntity<Long> implements AggregateRoot {

    private Long cursoId;       // FK a Curso (otro agregado)
    private Long profesorId;    // FK a Profesor (otro agregado)
    private String codigo;
    private int capacidadMaxima;
    private int matriculados;
    private String aula;
    private String horario;
    private String dias;
    private PeriodoAcademico periodoAcademico;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private LocalDateTime fechaRegistro;
    private boolean activo;

    private Seccion() {
        this.fechaRegistro = LocalDateTime.now();
        this.activo = true;
        this.matriculados = 0;
    }

    public static Seccion crear(
            Long cursoId,
            Long profesorId,
            String codigo,
            int capacidadMaxima,
            PeriodoAcademico periodoAcademico) {

        Seccion seccion = new Seccion();
        seccion.validarCursoId(cursoId);
        seccion.validarProfesorId(profesorId);
        seccion.validarCodigo(codigo);
        seccion.validarCapacidad(capacidadMaxima);

        seccion.cursoId = cursoId;
        seccion.profesorId = profesorId;
        seccion.codigo = codigo;
        seccion.capacidadMaxima = capacidadMaxima;
        seccion.periodoAcademico = periodoAcademico;

        return seccion;
    }

    public void configurarHorario(String aula, String horario, String dias) {
        this.aula = aula;
        this.horario = horario;
        this.dias = dias;
    }

    public void configurarFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        if (fechaInicio != null && fechaFin != null && fechaInicio.isAfter(fechaFin)) {
            throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public boolean tieneCapacidadDisponible() {
        return matriculados < capacidadMaxima;
    }

    public void incrementarMatriculados() {
        if (!tieneCapacidadDisponible()) {
            throw new IllegalStateException("La sección ha alcanzado su capacidad máxima");
        }
        this.matriculados++;
    }

    public void decrementarMatriculados() {
        if (this.matriculados > 0) {
            this.matriculados--;
        }
    }

    public int getCapacidadDisponible() {
        return capacidadMaxima - matriculados;
    }

    public void desactivar() {
        this.activo = false;
    }

    public void activar() {
        this.activo = true;
    }

    private void validarCursoId(Long cursoId) {
        if (cursoId == null) {
            throw new IllegalArgumentException("El ID del curso es obligatorio");
        }
    }

    private void validarProfesorId(Long profesorId) {
        if (profesorId == null) {
            throw new IllegalArgumentException("El ID del profesor es obligatorio");
        }
    }

    private void validarCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de la sección es obligatorio");
        }
    }

    private void validarCapacidad(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0");
        }
        if (capacidad > 100) {
            throw new IllegalArgumentException("La capacidad no puede exceder 100 estudiantes");
        }
    }

    // Getters
    public Long getCursoId() {
        return cursoId;
    }

    public Long getProfesorId() {
        return profesorId;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public int getMatriculados() {
        return matriculados;
    }

    public String getAula() {
        return aula;
    }

    public String getHorario() {
        return horario;
    }

    public String getDias() {
        return dias;
    }

    public PeriodoAcademico getPeriodoAcademico() {
        return periodoAcademico;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public boolean isActivo() {
        return activo;
    }
}

