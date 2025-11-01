package org.softprimesolutions.cleanarquniversity.domain.repository;

import org.softprimesolutions.cleanarquniversity.domain.entity.Matricula;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.PeriodoAcademico;

import java.util.List;
import java.util.Optional;

/**
 * Port (interfaz de puerto) del repositorio de Matrícula
 */
public interface MatriculaRepository {

    Matricula guardar(Matricula matricula);

    Optional<Matricula> buscarPorId(Long id);

    List<Matricula> buscarPorEstudianteId(Long estudianteId);

    List<Matricula> buscarPorSeccionId(Long seccionId);

    List<Matricula> buscarPorEstudianteYPeriodo(Long estudianteId, PeriodoAcademico periodo);

    List<Matricula> listarTodas();

    void eliminar(Long id);

    boolean existeMatricula(Long estudianteId, Long seccionId);

    int contarMatriculasPorSeccion(Long seccionId);
}

