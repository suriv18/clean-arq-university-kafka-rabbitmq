package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper;

import org.softprimesolutions.cleanarquniversity.domain.entity.Carrera;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.CarreraJpaEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper entre Carrera (Domain) y CarreraJpaEntity (JPA)
 */
@Component
public class CarreraPersistenceMapper {

    public Carrera toDomain(CarreraJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }

        Carrera carrera = Carrera.crear(
                jpaEntity.getFacultadId(),
                jpaEntity.getNombre(),
                jpaEntity.getDuracionSemestres(),
                jpaEntity.getTituloOtorgado()
        );

        if (jpaEntity.getId() != null) {
            carrera.setId(jpaEntity.getId());
        }

        if (jpaEntity.getDescripcion() != null) {
            carrera.actualizarDescripcion(jpaEntity.getDescripcion());
        }

        if (!jpaEntity.getActivo()) {
            carrera.desactivar();
        }

        return carrera;
    }

    public CarreraJpaEntity toJpa(Carrera carrera) {
        if (carrera == null) {
            return null;
        }

        CarreraJpaEntity jpaEntity = new CarreraJpaEntity();
        jpaEntity.setId(carrera.getId());
        jpaEntity.setFacultadId(carrera.getFacultadId());
        jpaEntity.setNombre(carrera.getNombre());
        jpaEntity.setDescripcion(carrera.getDescripcion());
        jpaEntity.setDuracionSemestres(carrera.getDuracionSemestres());
        jpaEntity.setTituloOtorgado(carrera.getTituloOtorgado());
        jpaEntity.setFechaRegistro(carrera.getFechaRegistro());
        jpaEntity.setActivo(carrera.isActivo());

        return jpaEntity;
    }
}

