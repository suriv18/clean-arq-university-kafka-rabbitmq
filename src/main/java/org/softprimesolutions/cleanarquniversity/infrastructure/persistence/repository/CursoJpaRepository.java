package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository;

import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.CursoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio Spring Data JPA para Curso
 */
@Repository
public interface CursoJpaRepository extends JpaRepository<CursoJpaEntity, Long> {

    Optional<CursoJpaEntity> findByCodigo(String codigo);

    List<CursoJpaEntity> findByCarreraId(Long carreraId);

    List<CursoJpaEntity> findByNivelSemestre(Integer nivelSemestre);

    List<CursoJpaEntity> findByActivoTrue();

    boolean existsByCodigo(String codigo);
}

