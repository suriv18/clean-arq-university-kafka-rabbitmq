package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository;

import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.ProfesorJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio Spring Data JPA para Profesor
 */
@Repository
public interface ProfesorJpaRepository extends JpaRepository<ProfesorJpaEntity, Long> {

    Optional<ProfesorJpaEntity> findByTipoDocumentoIdAndDocumentoIdentidad(String tipoDocumentoId, String documentoIdentidad);

    Optional<ProfesorJpaEntity> findByEmail(String email);

    List<ProfesorJpaEntity> findByActivoTrue();

    boolean existsByTipoDocumentoIdAndDocumentoIdentidad(String tipoDocumentoId, String documentoIdentidad);

    boolean existsByEmail(String email);

    @Query("SELECT p FROM ProfesorJpaEntity p WHERE LOWER(p.especialidad) LIKE LOWER(CONCAT('%', :especialidad, '%'))")
    List<ProfesorJpaEntity> buscarPorEspecialidad(@Param("especialidad") String especialidad);
}

