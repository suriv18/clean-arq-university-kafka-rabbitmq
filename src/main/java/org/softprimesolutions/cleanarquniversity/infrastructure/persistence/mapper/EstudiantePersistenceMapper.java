package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper;

import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Telefono;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.EstudianteJpaEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper entre Estudiante (Domain) y EstudianteJpaEntity (JPA)
 */
@Component
public class EstudiantePersistenceMapper {

    public Estudiante toDomain(EstudianteJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }

        DocumentoIdentidad documento = new DocumentoIdentidad(
                jpaEntity.getTipoDocumentoId(),
                jpaEntity.getDocumentoIdentidad()
        );

        Email email = new Email(jpaEntity.getEmail());

        Telefono telefono = jpaEntity.getTelefono() != null
                ? new Telefono(jpaEntity.getTelefono())
                : null;

        Estudiante estudiante = Estudiante.crear(
                jpaEntity.getNombre(),
                jpaEntity.getApellido(),
                documento,
                email,
                jpaEntity.getFechaNacimiento()
        );

        // Setear ID y otros campos
        if (jpaEntity.getId() != null) {
            estudiante.setId(jpaEntity.getId());
        }
        if (telefono != null || jpaEntity.getDireccion() != null) {
            estudiante.actualizarInformacionContacto(email, telefono, jpaEntity.getDireccion());
        }
        if (!jpaEntity.getActivo()) {
            estudiante.desactivar();
        }

        return estudiante;
    }

    public EstudianteJpaEntity toJpa(Estudiante estudiante) {
        if (estudiante == null) {
            return null;
        }

        EstudianteJpaEntity jpaEntity = new EstudianteJpaEntity();
        jpaEntity.setId(estudiante.getId());
        jpaEntity.setNombre(estudiante.getNombre());
        jpaEntity.setApellido(estudiante.getApellido());
        jpaEntity.setTipoDocumentoId(estudiante.getDocumentoIdentidad().getTipo().getId());
        jpaEntity.setDocumentoIdentidad(estudiante.getDocumentoIdentidad().getNumero());
        jpaEntity.setEmail(estudiante.getEmail().getValue());
        jpaEntity.setTelefono(estudiante.getTelefono() != null ? estudiante.getTelefono().getNumero() : null);
        jpaEntity.setFechaNacimiento(estudiante.getFechaNacimiento());
        jpaEntity.setDireccion(estudiante.getDireccion());
        jpaEntity.setFechaRegistro(estudiante.getFechaRegistro());
        jpaEntity.setActivo(estudiante.isActivo());

        return jpaEntity;
    }
}

