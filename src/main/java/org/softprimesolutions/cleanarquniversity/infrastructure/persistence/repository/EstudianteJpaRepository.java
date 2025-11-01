package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository;

import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.EstudianteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio Spring Data JPA para Estudiante
 */
@Repository
public interface EstudianteJpaRepository extends JpaRepository<EstudianteJpaEntity, Long> {

    Optional<EstudianteJpaEntity> findByTipoDocumentoIdAndDocumentoIdentidad(String tipoDocumentoId, String documentoIdentidad);

    Optional<EstudianteJpaEntity> findByEmail(String email);

    List<EstudianteJpaEntity> findByActivoTrue();

    boolean existsByTipoDocumentoIdAndDocumentoIdentidad(String tipoDocumentoId, String documentoIdentidad);

    boolean existsByEmail(String email);

    @Query("SELECT e FROM EstudianteJpaEntity e WHERE LOWER(e.apellido) LIKE LOWER(CONCAT('%', :apellido, '%'))")
    List<EstudianteJpaEntity> buscarPorApellido(@Param("apellido") String apellido);
}

