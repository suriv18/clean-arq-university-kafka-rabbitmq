package org.softprimesolutions.cleanarquniversity.domain.repository;

import org.softprimesolutions.cleanarquniversity.domain.entity.Curso;

import java.util.List;
import java.util.Optional;

/**
 * Port (interfaz de puerto) del repositorio de Curso
 */
public interface CursoRepository {

    Curso guardar(Curso curso);

    Optional<Curso> buscarPorId(Long id);

    Optional<Curso> buscarPorCodigo(String codigo);

    List<Curso> buscarPorCarreraId(Long carreraId);

    List<Curso> buscarPorNivelSemestre(int nivelSemestre);

    List<Curso> listarTodos();

    List<Curso> listarActivos();

    void eliminar(Long id);

    boolean existePorCodigo(String codigo);
}

