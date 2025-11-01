package org.softprimesolutions.cleanarquniversity.domain.repository;

import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.PeriodoAcademico;

import java.util.List;
import java.util.Optional;

/**
 * Port (interfaz de puerto) del repositorio de Sección
 *
 * NOTA: Aunque en DDD puro Seccion sería parte del agregado Curso,
 * en este proyecto se adapta a la realidad de la BD donde Seccion tiene
 * su propia tabla con PK independiente y ciclo de vida separado.
 */
public interface SeccionRepository {

    /**
     * Guarda o actualiza una sección
     */
    Seccion guardar(Seccion seccion);

    /**
     * Busca una sección por su ID
     */
    Optional<Seccion> buscarPorId(Long id);

    /**
     * Lista todas las secciones de un curso
     */
    List<Seccion> buscarPorCursoId(Long cursoId);

    /**
     * Lista todas las secciones de un profesor
     */
    List<Seccion> buscarPorProfesorId(Long profesorId);

    /**
     * Lista todas las secciones de un periodo académico
     */
    List<Seccion> buscarPorPeriodo(PeriodoAcademico periodo);

    /**
     * Lista las secciones de un curso en un periodo específico
     */
    List<Seccion> buscarPorCursoYPeriodo(Long cursoId, PeriodoAcademico periodo);

    /**
     * Lista todas las secciones del sistema
     */
    List<Seccion> listarTodas();

    /**
     * Lista solo las secciones activas
     */
    List<Seccion> listarActivas();

    /**
     * Elimina una sección (soft delete)
     */
    void eliminar(Long id);

    /**
     * Verifica si existe una sección con código y periodo específicos
     */
    boolean existeSeccion(Long cursoId, String codigo, PeriodoAcademico periodo);

    /**
     * Cuenta las matrículas activas de una sección
     */
    int contarMatriculasActivas(Long seccionId);
}

