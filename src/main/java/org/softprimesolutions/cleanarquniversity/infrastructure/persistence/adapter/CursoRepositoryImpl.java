package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.adapter;

import org.softprimesolutions.cleanarquniversity.domain.entity.Curso;
import org.softprimesolutions.cleanarquniversity.domain.repository.CursoRepository;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper.CursoPersistenceMapper;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository.CursoJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementación del repositorio de Curso usando Spring Data JPA
 * Adapter que conecta el puerto (interface del dominio) con Spring Data
 */
@Repository
public class CursoRepositoryImpl implements CursoRepository {

    private final CursoJpaRepository jpaRepository;
    private final CursoPersistenceMapper mapper;

    public CursoRepositoryImpl(CursoJpaRepository jpaRepository, CursoPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Curso guardar(Curso curso) {
        var jpaEntity = mapper.toJpa(curso);
        var saved = jpaRepository.save(jpaEntity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Curso> buscarPorId(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Curso> buscarPorCodigo(String codigo) {
        return jpaRepository.findByCodigo(codigo)
                .map(mapper::toDomain);
    }

    @Override
    public List<Curso> buscarPorCarreraId(Long carreraId) {
        return jpaRepository.findByCarreraId(carreraId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Curso> buscarPorNivelSemestre(int nivelSemestre) {
        return jpaRepository.findByNivelSemestre(nivelSemestre)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Curso> listarTodos() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Curso> listarActivos() {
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
    public boolean existePorCodigo(String codigo) {
        return jpaRepository.existsByCodigo(codigo);
    }
}

