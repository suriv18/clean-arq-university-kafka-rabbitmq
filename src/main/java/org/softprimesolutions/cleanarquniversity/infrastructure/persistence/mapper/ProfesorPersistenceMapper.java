package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper;

import org.softprimesolutions.cleanarquniversity.domain.entity.Profesor;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Telefono;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.ProfesorJpaEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper entre Profesor (Domain) y ProfesorJpaEntity (JPA)
 */
@Component
public class ProfesorPersistenceMapper {

    public Profesor toDomain(ProfesorJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }

        DocumentoIdentidad documento = new DocumentoIdentidad(
                jpaEntity.getTipoDocumentoId(),
                jpaEntity.getDocumentoIdentidad()
        );

        Email email = new Email(jpaEntity.getEmail());

        Profesor profesor = Profesor.crear(
                jpaEntity.getNombre(),
                jpaEntity.getApellido(),
                documento,
                email,
                jpaEntity.getEspecialidad(),
                jpaEntity.getTituloAcademico()
        );

        if (jpaEntity.getId() != null) {
            profesor.setId(jpaEntity.getId());
        }

        if (jpaEntity.getTelefono() != null) {
            Telefono telefono = new Telefono(jpaEntity.getTelefono());
            profesor.actualizarInformacionContacto(email, telefono);
        }

        if (!jpaEntity.getActivo()) {
            profesor.desactivar();
        }

        return profesor;
    }

    public ProfesorJpaEntity toJpa(Profesor profesor) {
        if (profesor == null) {
            return null;
        }

        ProfesorJpaEntity jpaEntity = new ProfesorJpaEntity();
        jpaEntity.setId(profesor.getId());
        jpaEntity.setNombre(profesor.getNombre());
        jpaEntity.setApellido(profesor.getApellido());
        jpaEntity.setTipoDocumentoId(profesor.getDocumentoIdentidad().getTipo().getId());
        jpaEntity.setDocumentoIdentidad(profesor.getDocumentoIdentidad().getNumero());
        jpaEntity.setEmail(profesor.getEmail().getValue());
        jpaEntity.setTelefono(profesor.getTelefono() != null ? profesor.getTelefono().getNumero() : null);
        jpaEntity.setEspecialidad(profesor.getEspecialidad());
        jpaEntity.setTituloAcademico(profesor.getTituloAcademico());
        jpaEntity.setFechaRegistro(profesor.getFechaRegistro());
        jpaEntity.setActivo(profesor.isActivo());

        return jpaEntity;
    }
}

