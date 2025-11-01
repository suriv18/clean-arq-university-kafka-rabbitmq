package org.softprimesolutions.cleanarquniversity.domain.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Aggregate Root: Curso
 * Representa un curso académico en el sistema
 *
 * NOTA ARQUITECTURA: En DDD puro, Curso gestionaría sus secciones como entidades hijas.
 * Sin embargo, para adaptarse a la BD existente donde Seccion tiene tabla propia con PK
 * independiente, las secciones se consultan a través de SeccionRepository.buscarPorCursoId().
 *
 * Esta es una decisión pragmática que favorece:
 * - Mejor performance (lazy loading de secciones)
 * - Alineación con la estructura de la BD
 * - Queries más simples
 */
public class Curso extends BaseEntity<Long> implements AggregateRoot {

    private Long carreraId;  // Referencia a Carrera (otro agregado)
    private String codigo;
    private String nombre;
    private String descripcion;
    private int creditos;
    private int nivelSemestre;
    private List<Long> prerequisitosIds;  // Referencias a otros Cursos
    // NO tiene List<Seccion> secciones - se consultan via SeccionRepository
    private LocalDateTime fechaRegistro;
    private boolean activo;

    private Curso() {
        this.fechaRegistro = LocalDateTime.now();
        this.activo = true;
        this.prerequisitosIds = new ArrayList<>();
    }

    public static Curso crear(
            Long carreraId,
            String codigo,
            String nombre,
            int creditos,
            int nivelSemestre) {

        Curso curso = new Curso();
        curso.validarCarreraId(carreraId);
        curso.validarCodigo(codigo);
        curso.validarNombre(nombre);
        curso.validarCreditos(creditos);
        curso.validarNivelSemestre(nivelSemestre);

        curso.carreraId = carreraId;
        curso.codigo = codigo;
        curso.nombre = nombre;
        curso.creditos = creditos;
        curso.nivelSemestre = nivelSemestre;

        return curso;
    }

    // Gestión de prerequisitos
    public void agregarPrerequisito(Long cursoPrerequistoId) {
        if (cursoPrerequistoId == null) {
            throw new IllegalArgumentException("El ID del prerequisito no puede ser nulo");
        }
        if (cursoPrerequistoId.equals(this.id)) {
            throw new IllegalArgumentException("Un curso no puede ser prerequisito de sí mismo");
        }
        if (!prerequisitosIds.contains(cursoPrerequistoId)) {
            prerequisitosIds.add(cursoPrerequistoId);
        }
    }

    public void removerPrerequisito(Long cursoPrerequistoId) {
        prerequisitosIds.remove(cursoPrerequistoId);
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

    public boolean tienePrerequisitos() {
        return !prerequisitosIds.isEmpty();
    }

    private void validarCarreraId(Long carreraId) {
        if (carreraId == null) {
            throw new IllegalArgumentException("El ID de la carrera es obligatorio");
        }
    }

    private void validarCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del curso es obligatorio");
        }
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del curso es obligatorio");
        }
    }

    private void validarCreditos(int creditos) {
        if (creditos <= 0) {
            throw new IllegalArgumentException("Los créditos deben ser mayores a 0");
        }
        if (creditos > 10) {
            throw new IllegalArgumentException("Los créditos no pueden exceder 10");
        }
    }

    private void validarNivelSemestre(int nivelSemestre) {
        if (nivelSemestre <= 0) {
            throw new IllegalArgumentException("El nivel/semestre debe ser mayor a 0");
        }
    }

    // Getters
    public Long getCarreraId() {
        return carreraId;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCreditos() {
        return creditos;
    }

    public int getNivelSemestre() {
        return nivelSemestre;
    }

    public List<Long> getPrerequisitosIds() {
        return Collections.unmodifiableList(prerequisitosIds);
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public boolean isActivo() {
        return activo;
    }
}

