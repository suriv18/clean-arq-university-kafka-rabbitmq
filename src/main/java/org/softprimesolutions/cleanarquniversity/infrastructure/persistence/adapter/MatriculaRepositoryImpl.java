package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.adapter;

import org.softprimesolutions.cleanarquniversity.domain.entity.Matricula;
import org.softprimesolutions.cleanarquniversity.domain.repository.MatriculaRepository;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.PeriodoAcademico;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper.MatriculaPersistenceMapper;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository.MatriculaJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementación del repositorio de Matricula usando Spring Data JPA
 * Adapter que conecta el puerto (interface del dominio) con Spring Data
 */
@Repository
public class MatriculaRepositoryImpl implements MatriculaRepository {

    private final MatriculaJpaRepository jpaRepository;
    private final MatriculaPersistenceMapper mapper;

    public MatriculaRepositoryImpl(MatriculaJpaRepository jpaRepository, MatriculaPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Matricula guardar(Matricula matricula) {
        var jpaEntity = mapper.toJpa(matricula);
        var saved = jpaRepository.save(jpaEntity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Matricula> buscarPorId(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Matricula> buscarPorEstudianteId(Long estudianteId) {
        return jpaRepository.findByEstudianteId(estudianteId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Matricula> buscarPorSeccionId(Long seccionId) {
        return jpaRepository.findBySeccionId(seccionId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Matricula> buscarPorEstudianteYPeriodo(Long estudianteId, PeriodoAcademico periodo) {
        return jpaRepository.findByEstudianteIdAndPeriodo(
                estudianteId,
                periodo.getValor())
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Matricula> listarTodas() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existeMatricula(Long estudianteId, Long seccionId) {
        return jpaRepository.existeMatriculaActiva(estudianteId, seccionId);
    }

    @Override
    public void eliminar(Long id) {
        if (id != null) {
            jpaRepository.deleteById(id);
        }
    }

    @Override
    public int contarMatriculasPorSeccion(Long seccionId) {
        return (int) jpaRepository.countBySeccionId(seccionId);
    }
}

