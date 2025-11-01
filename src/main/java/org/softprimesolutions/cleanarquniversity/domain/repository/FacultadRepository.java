package org.softprimesolutions.cleanarquniversity.domain.repository;

import org.softprimesolutions.cleanarquniversity.domain.entity.Facultad;

import java.util.List;
import java.util.Optional;

/**
 * Port (interfaz de puerto) del repositorio de Facultad
 * Facultad es un Aggregate Root que gestiona sus propias Carreras
 */
public interface FacultadRepository {

    Facultad guardar(Facultad facultad);

    Optional<Facultad> buscarPorId(Long id);


    Optional<Facultad> buscarPorNombre(String nombre);

    List<Facultad> listarTodas();

    List<Facultad> listarActivas();

    void eliminar(Long id);


    boolean existePorNombre(String nombre);
}

