package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.adapter;

import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;
import org.softprimesolutions.cleanarquniversity.domain.repository.SeccionRepository;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.PeriodoAcademico;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper.SeccionPersistenceMapper;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository.SeccionJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementación del repositorio de Seccion usando Spring Data JPA
 */
@Repository
public class SeccionRepositoryImpl implements SeccionRepository {

    private final SeccionJpaRepository jpaRepository;
    private final SeccionPersistenceMapper mapper;

    public SeccionRepositoryImpl(SeccionJpaRepository jpaRepository, SeccionPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Seccion guardar(Seccion seccion) {
        var jpaEntity = mapper.toJpa(seccion);
        var saved = jpaRepository.save(jpaEntity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Seccion> buscarPorId(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Seccion> buscarPorCursoId(Long cursoId) {
        return jpaRepository.findByCursoId(cursoId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Seccion> buscarPorProfesorId(Long profesorId) {
        return jpaRepository.findByProfesorId(profesorId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Seccion> buscarPorPeriodo(PeriodoAcademico periodo) {
        return jpaRepository.findByPeriodoAcademico(periodo.getValor())
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Seccion> buscarPorCursoYPeriodo(Long cursoId, PeriodoAcademico periodo) {
        return jpaRepository.findByCursoIdAndPeriodoAcademico(
                cursoId,
                periodo.getValor())
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Seccion> listarTodas() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Seccion> listarActivas() {
        return jpaRepository.findByActivoTrue()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void eliminar(Long id) {
        if (id != null) {
            jpaRepository.deleteById(id);
        }
    }

    @Override
    public boolean existeSeccion(Long cursoId, String codigo, PeriodoAcademico periodo) {
        return jpaRepository.existsByCursoIdAndCodigoAndPeriodoAcademico(
                cursoId,
                codigo,
                periodo.getValor());
    }

    @Override
    public int contarMatriculasActivas(Long seccionId) {
        return jpaRepository.contarMatriculasActivas(seccionId);
    }
}

