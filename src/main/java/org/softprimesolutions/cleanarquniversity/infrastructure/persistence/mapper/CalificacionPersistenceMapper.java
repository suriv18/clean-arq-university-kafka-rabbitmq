package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper;

import org.softprimesolutions.cleanarquniversity.domain.entity.Calificacion;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.CalificacionJpaEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre Calificacion (dominio) y CalificacionJpaEntity (persistencia)
 */
@Component
public class CalificacionPersistenceMapper {

    /**
     * Convierte una entidad de dominio Calificacion a CalificacionJpaEntity
     * @param calificacion Entidad de dominio
     * @return Entidad JPA
     */
    public CalificacionJpaEntity toJpaEntity(Calificacion calificacion) {
        if (calificacion == null) {
            return null;
        }

        CalificacionJpaEntity entity = new CalificacionJpaEntity();
        entity.setId(calificacion.getId());
        entity.setNota(calificacion.getNota());
        entity.setObservacion(calificacion.getObservacion());
        entity.setFechaRegistro(calificacion.getFechaRegistro());

        return entity;
    }

    /**
     * Convierte una entidad JPA CalificacionJpaEntity a Calificacion (dominio)
     * Nota: No se reconstruye desde JPA en este caso porque Calificacion es parte del agregado Matricula
     * Este método es útil para consultas de solo lectura
     * @param entity Entidad JPA
     * @return Entidad de dominio
     */
    public Calificacion toDomainEntity(CalificacionJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        // Para reconstruir desde persistencia, necesitarías un método factory en Calificacion
        // que permita reconstruir desde persistencia

        throw new UnsupportedOperationException(
            "Las Calificaciones deben ser reconstruidas como parte del agregado Matricula"
        );
    }
}

