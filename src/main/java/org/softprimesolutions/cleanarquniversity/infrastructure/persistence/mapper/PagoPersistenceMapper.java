package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper;

import org.softprimesolutions.cleanarquniversity.domain.entity.Pago;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Dinero;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.PagoJpaEntity;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Mapper para convertir entre Pago (dominio) y PagoJpaEntity (persistencia)
 */
@Component
public class PagoPersistenceMapper {

    /**
     * Convierte una entidad de dominio Pago a PagoJpaEntity
     * @param pago Entidad de dominio
     * @return Entidad JPA
     */
    public PagoJpaEntity toJpaEntity(Pago pago) {
        if (pago == null) {
            return null;
        }

        PagoJpaEntity entity = new PagoJpaEntity();
        entity.setId(pago.getId());
        entity.setFechaPago(pago.getFechaPago());
        entity.setMonto(pago.getMonto().getMonto());
        entity.setMetodoPago(pago.getMetodoPago());
        entity.setReferencia(pago.getReferencia());
        entity.setEstado(pago.getEstado().name());
        entity.setFechaRegistro(pago.getFechaRegistro());

        return entity;
    }

    /**
     * Convierte una entidad JPA PagoJpaEntity a Pago (dominio)
     * Nota: No se reconstruye desde JPA en este caso porque Pago es parte del agregado Matricula
     * Este método es útil para consultas de solo lectura
     * @param entity Entidad JPA
     * @return Entidad de dominio
     */
    public Pago toDomainEntity(PagoJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        // Para reconstruir desde persistencia, usamos reflexión o un constructor especial
        // Por ahora, esto es un placeholder ya que Pago debe ser creado a través de Matricula

        // En una implementación real, necesitarías un método factory en Pago
        // que permita reconstruir desde persistencia

        throw new UnsupportedOperationException(
            "Los Pagos deben ser reconstruidos como parte del agregado Matricula"
        );
    }

    /**
     * Convierte PagoJpaEntity a Dinero
     * @param entity Entidad JPA
     * @return Value Object Dinero
     */
    public Dinero toDinero(PagoJpaEntity entity) {
        if (entity == null || entity.getMonto() == null) {
            return new Dinero(BigDecimal.ZERO.doubleValue());
        }
        return new Dinero(entity.getMonto().doubleValue());
    }
}

