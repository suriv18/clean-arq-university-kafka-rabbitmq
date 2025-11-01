package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository;

import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.MatriculaJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio Spring Data JPA para Matricula
 */
@Repository
public interface MatriculaJpaRepository extends JpaRepository<MatriculaJpaEntity, Long> {

    List<MatriculaJpaEntity> findByEstudianteId(Long estudianteId);

    List<MatriculaJpaEntity> findBySeccionId(Long seccionId);

    @Query("SELECT m FROM MatriculaJpaEntity m " +
           "JOIN SeccionJpaEntity s ON m.seccionId = s.id " +
           "WHERE m.estudianteId = :estudianteId AND s.periodoAcademico = :periodoAcademico")
    List<MatriculaJpaEntity> findByEstudianteIdAndPeriodo(
            @Param("estudianteId") Long estudianteId,
            @Param("periodoAcademico") String periodoAcademico);

    boolean existsByEstudianteIdAndSeccionId(Long estudianteId, Long seccionId);

    @Query("SELECT CASE WHEN COUNT(m) > 0 THEN true ELSE false END FROM MatriculaJpaEntity m " +
           "WHERE m.estudianteId = :estudianteId AND m.seccionId = :seccionId AND m.estado != 'ANULADO'")
    boolean existeMatriculaActiva(@Param("estudianteId") Long estudianteId, @Param("seccionId") Long seccionId);

    long countBySeccionId(Long seccionId);
}

