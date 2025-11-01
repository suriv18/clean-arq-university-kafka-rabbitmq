package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper;

import org.softprimesolutions.cleanarquniversity.domain.entity.Matricula;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Dinero;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.MatriculaJpaEntity;
import org.springframework.stereotype.Component;


/**
 * Mapper entre Matricula (Domain) y MatriculaJpaEntity (JPA)
 */
@Component
public class MatriculaPersistenceMapper {

    public Matricula toDomain(MatriculaJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }

        Dinero costo = new Dinero(
                jpaEntity.getCosto(),
                jpaEntity.getMoneda() != null ? jpaEntity.getMoneda() : "PEN"
        );

        Matricula matricula = Matricula.crear(
                jpaEntity.getEstudianteId(),
                jpaEntity.getSeccionId(),
                costo
        );

        if (jpaEntity.getId() != null) {
            matricula.setId(jpaEntity.getId());
        }

        // Restaurar estado según el valor en BD
        if ("PAGADO".equals(jpaEntity.getEstado())) {
            // Ya está pagada según la BD
        } else if ("ANULADO".equals(jpaEntity.getEstado())) {
            matricula.anular();
        } else if ("COMPLETADO".equals(jpaEntity.getEstado())) {
            // Completada
        }

        // Los pagos y calificaciones se cargarían separadamente si es necesario

        return matricula;
    }

    public MatriculaJpaEntity toJpa(Matricula matricula) {
        if (matricula == null) {
            return null;
        }

        MatriculaJpaEntity jpaEntity = new MatriculaJpaEntity();
        jpaEntity.setId(matricula.getId());
        jpaEntity.setEstudianteId(matricula.getEstudianteId());
        jpaEntity.setSeccionId(matricula.getSeccionId());
        jpaEntity.setFechaMatricula(matricula.getFechaMatricula());
        jpaEntity.setEstado(matricula.getEstado().name());
        jpaEntity.setCosto(matricula.getCosto().getMonto());
        jpaEntity.setMoneda(matricula.getCosto().getMoneda());
        // metodoPago se maneja a través de la entidad Pago
        jpaEntity.setFechaRegistro(matricula.getFechaRegistro());

        return jpaEntity;
    }
}

