package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository;

import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.PagoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para Pago
 * Interfaz de acceso a datos para la tabla 'pago'
 */
@Repository
public interface PagoJpaRepository extends JpaRepository<PagoJpaEntity, Long> {

    /**
     * Buscar todos los pagos asociados a una matrícula
     * @param matriculaId ID de la matrícula
     * @return Lista de pagos
     */
    List<PagoJpaEntity> findByMatriculaId(Long matriculaId);

    /**
     * Buscar pagos por estado
     * @param estado Estado del pago
     * @return Lista de pagos
     */
    List<PagoJpaEntity> findByEstado(String estado);

    /**
     * Buscar pagos por método de pago
     * @param metodoPago Método de pago
     * @return Lista de pagos
     */
    List<PagoJpaEntity> findByMetodoPago(String metodoPago);
}

