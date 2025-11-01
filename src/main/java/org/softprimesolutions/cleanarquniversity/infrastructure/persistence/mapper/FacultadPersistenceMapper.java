package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper;

import org.softprimesolutions.cleanarquniversity.domain.entity.Facultad;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.FacultadJpaEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper entre Facultad (Domain) y FacultadJpaEntity (JPA)
 */
@Component
public class FacultadPersistenceMapper {

    public Facultad toDomain(FacultadJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }

        Facultad facultad = Facultad.crear(
                jpaEntity.getNombre(),
                jpaEntity.getDecano()
        );

        if (jpaEntity.getId() != null) {
            facultad.setId(jpaEntity.getId());
        }

        if (jpaEntity.getDescripcion() != null || jpaEntity.getUbicacion() != null) {
            facultad.actualizarInformacion(jpaEntity.getDescripcion(), jpaEntity.getUbicacion());
        }

        if (!jpaEntity.getActivo()) {
            facultad.desactivar();
        }

        return facultad;
    }

    public FacultadJpaEntity toJpa(Facultad facultad) {
        if (facultad == null) {
            return null;
        }

        FacultadJpaEntity jpaEntity = new FacultadJpaEntity();
        jpaEntity.setId(facultad.getId());
        jpaEntity.setNombre(facultad.getNombre());
        jpaEntity.setDescripcion(facultad.getDescripcion());
        jpaEntity.setUbicacion(facultad.getUbicacion());
        jpaEntity.setDecano(facultad.getDecano());
        jpaEntity.setFechaRegistro(facultad.getFechaRegistro());
        jpaEntity.setActivo(facultad.isActivo());

        return jpaEntity;
    }
}

