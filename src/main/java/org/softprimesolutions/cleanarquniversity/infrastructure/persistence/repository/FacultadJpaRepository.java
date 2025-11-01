package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository;

import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.FacultadJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio Spring Data JPA para Facultad
 */
@Repository
public interface FacultadJpaRepository extends JpaRepository<FacultadJpaEntity, Long> {

    Optional<FacultadJpaEntity> findByNombre(String nombre);

    List<FacultadJpaEntity> findByActivoTrue();

    boolean existsByNombre(String nombre);
}

