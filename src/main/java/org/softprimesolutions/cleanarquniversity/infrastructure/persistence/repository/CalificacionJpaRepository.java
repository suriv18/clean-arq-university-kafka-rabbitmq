package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository;

import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.CalificacionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio JPA para Calificacion
 * Interfaz de acceso a datos para la tabla 'calificacion'
 */
@Repository
public interface CalificacionJpaRepository extends JpaRepository<CalificacionJpaEntity, Long> {

    /**
     * Buscar la calificación de una matrícula específica
     * @param matriculaId ID de la matrícula
     * @return Optional con la calificación si existe
     */
    Optional<CalificacionJpaEntity> findByMatriculaId(Long matriculaId);

    /**
     * Verificar si existe una calificación para una matrícula
     * @param matriculaId ID de la matrícula
     * @return true si existe, false si no
     */
    boolean existsByMatriculaId(Long matriculaId);

    /**
     * Eliminar la calificación de una matrícula
     * @param matriculaId ID de la matrícula
     */
    void deleteByMatriculaId(Long matriculaId);
}

