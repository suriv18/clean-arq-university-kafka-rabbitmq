package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository;

import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.SeccionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio Spring Data JPA para Seccion
 */
@Repository
public interface SeccionJpaRepository extends JpaRepository<SeccionJpaEntity, Long> {

    List<SeccionJpaEntity> findByCursoId(Long cursoId);

    List<SeccionJpaEntity> findByProfesorId(Long profesorId);

    List<SeccionJpaEntity> findByPeriodoAcademico(String periodoAcademico);

    List<SeccionJpaEntity> findByCursoIdAndPeriodoAcademico(Long cursoId, String periodoAcademico);

    List<SeccionJpaEntity> findByActivoTrue();

    boolean existsByCursoIdAndCodigoAndPeriodoAcademico(Long cursoId, String codigo, String periodoAcademico);

    @Query("SELECT COUNT(m) FROM MatriculaJpaEntity m WHERE m.seccionId = :seccionId AND m.estado != 'ANULADO'")
    int contarMatriculasActivas(@Param("seccionId") Long seccionId);
}

