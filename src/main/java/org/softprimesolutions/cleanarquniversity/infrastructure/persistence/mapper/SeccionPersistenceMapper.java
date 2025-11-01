package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper;

import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.PeriodoAcademico;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.SeccionJpaEntity;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository.SeccionJpaRepository;
import org.springframework.stereotype.Component;

/**
 * Mapper entre Seccion (Domain) y SeccionJpaEntity (JPA)
 */
@Component
public class SeccionPersistenceMapper {

    private final SeccionJpaRepository seccionJpaRepository;

    public SeccionPersistenceMapper(SeccionJpaRepository seccionJpaRepository) {
        this.seccionJpaRepository = seccionJpaRepository;
    }

    public Seccion toDomain(SeccionJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }

        PeriodoAcademico periodo = new PeriodoAcademico(jpaEntity.getPeriodoAcademico());

        Seccion seccion = Seccion.crear(
                jpaEntity.getCursoId(),
                jpaEntity.getProfesorId(),
                jpaEntity.getCodigo(),
                jpaEntity.getCapacidadMaxima(),
                periodo
        );

        // Setear ID y otros campos
        if (jpaEntity.getId() != null) {
            seccion.setId(jpaEntity.getId());
        }

        if (jpaEntity.getAula() != null || jpaEntity.getHorario() != null || jpaEntity.getDias() != null) {
            seccion.configurarHorario(jpaEntity.getAula(), jpaEntity.getHorario(), jpaEntity.getDias());
        }

        if (jpaEntity.getFechaInicio() != null || jpaEntity.getFechaFin() != null) {
            seccion.configurarFechas(jpaEntity.getFechaInicio(), jpaEntity.getFechaFin());
        }

        // Calcular matriculados dinámicamente desde la BD
        if (jpaEntity.getId() != null) {
            int matriculados = seccionJpaRepository.contarMatriculasActivas(jpaEntity.getId());
            for (int i = 0; i < matriculados; i++) {
                seccion.incrementarMatriculados();
            }
        }

        if (!jpaEntity.getActivo()) {
            seccion.desactivar();
        }

        return seccion;
    }

    public SeccionJpaEntity toJpa(Seccion seccion) {
        if (seccion == null) {
            return null;
        }

        SeccionJpaEntity jpaEntity = new SeccionJpaEntity();
        jpaEntity.setId(seccion.getId());
        jpaEntity.setCursoId(seccion.getCursoId());
        jpaEntity.setProfesorId(seccion.getProfesorId());
        jpaEntity.setCodigo(seccion.getCodigo());
        jpaEntity.setCapacidadMaxima(seccion.getCapacidadMaxima());
        // matriculados NO se persiste, es @Transient (se calcula dinámicamente)
        jpaEntity.setAula(seccion.getAula());
        jpaEntity.setHorario(seccion.getHorario());
        jpaEntity.setDias(seccion.getDias());
        jpaEntity.setPeriodoAcademico(seccion.getPeriodoAcademico().getValor());
        jpaEntity.setFechaInicio(seccion.getFechaInicio());
        jpaEntity.setFechaFin(seccion.getFechaFin());
        jpaEntity.setFechaRegistro(seccion.getFechaRegistro());
        jpaEntity.setActivo(seccion.isActivo());

        return jpaEntity;
    }
}

