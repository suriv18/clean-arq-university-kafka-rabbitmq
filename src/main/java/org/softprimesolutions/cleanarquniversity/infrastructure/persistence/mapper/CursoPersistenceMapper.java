package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper;

import org.softprimesolutions.cleanarquniversity.domain.entity.Curso;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.CursoJpaEntity;
import org.springframework.stereotype.Component;


/**
 * Mapper entre Curso (Domain) y CursoJpaEntity (JPA)
 */
@Component
public class CursoPersistenceMapper {

    public Curso toDomain(CursoJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }

        Curso curso = Curso.crear(
                jpaEntity.getCarreraId(),
                jpaEntity.getCodigo(),
                jpaEntity.getNombre(),
                jpaEntity.getCreditos(),
                jpaEntity.getNivelSemestre()
        );

        if (jpaEntity.getId() != null) {
            curso.setId(jpaEntity.getId());
        }

        if (jpaEntity.getDescripcion() != null) {
            curso.actualizarDescripcion(jpaEntity.getDescripcion());
        }

        // Los prerequisitos se cargarían desde la tabla prerrequisito
        // Por ahora dejamos la lista vacía, se cargaría en el repositorio si es necesario

        if (!jpaEntity.getActivo()) {
            curso.desactivar();
        }

        return curso;
    }

    public CursoJpaEntity toJpa(Curso curso) {
        if (curso == null) {
            return null;
        }

        CursoJpaEntity jpaEntity = new CursoJpaEntity();
        jpaEntity.setId(curso.getId());
        jpaEntity.setCarreraId(curso.getCarreraId());
        jpaEntity.setCodigo(curso.getCodigo());
        jpaEntity.setNombre(curso.getNombre());
        jpaEntity.setDescripcion(curso.getDescripcion());
        jpaEntity.setCreditos(curso.getCreditos());
        jpaEntity.setNivelSemestre(curso.getNivelSemestre());
        jpaEntity.setFechaRegistro(curso.getFechaRegistro());
        jpaEntity.setActivo(curso.isActivo());

        // Los prerequisitos se guardarían en la tabla prerrequisito separadamente

        return jpaEntity;
    }
}

