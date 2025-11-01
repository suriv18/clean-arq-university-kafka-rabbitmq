package org.softprimesolutions.cleanarquniversity.domain.repository;

import org.softprimesolutions.cleanarquniversity.domain.entity.Carrera;

import java.util.List;
import java.util.Optional;

/**
 * Port (interfaz de puerto) del repositorio de Carrera
 *
 * NOTA: Aunque en DDD puro Carrera sería parte del agregado Facultad,
 * en este proyecto se adapta a la realidad de la BD donde Carrera tiene
 * su propia tabla con PK independiente y ciclo de vida separado.
 */
public interface CarreraRepository {

    /**
     * Guarda o actualiza una carrera
     */
    Carrera guardar(Carrera carrera);

    /**
     * Busca una carrera por su ID
     */
    Optional<Carrera> buscarPorId(Long id);


    /**
     * Busca una carrera por su nombre
     */
    Optional<Carrera> buscarPorNombre(String nombre);

    /**
     * Lista todas las carreras de una facultad
     */
    List<Carrera> buscarPorFacultadId(Long facultadId);

    /**
     * Lista todas las carreras del sistema
     */
    List<Carrera> listarTodas();

    /**
     * Lista solo las carreras activas
     */
    List<Carrera> listarActivas();

    /**
     * Elimina una carrera (soft delete)
     */
    void eliminar(Long id);


    /**
     * Verifica si existe una carrera con un nombre específico
     */
    boolean existePorNombre(String nombre);
}

