package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository;

import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.CarreraJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio Spring Data JPA para Carrera
 */
@Repository
public interface CarreraJpaRepository extends JpaRepository<CarreraJpaEntity, Long> {

    Optional<CarreraJpaEntity> findByNombre(String nombre);

    List<CarreraJpaEntity> findByFacultadId(Long facultadId);

    List<CarreraJpaEntity> findByActivoTrue();


    boolean existsByNombre(String nombre);
}

