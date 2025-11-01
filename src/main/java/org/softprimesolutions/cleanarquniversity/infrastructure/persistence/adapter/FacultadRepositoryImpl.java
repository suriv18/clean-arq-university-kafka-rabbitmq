package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.adapter;

import org.softprimesolutions.cleanarquniversity.domain.entity.Facultad;
import org.softprimesolutions.cleanarquniversity.domain.repository.FacultadRepository;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper.FacultadPersistenceMapper;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository.FacultadJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementación del repositorio de Facultad usando Spring Data JPA
 * Adapter que conecta el puerto (interface del dominio) con Spring Data
 */
@Repository
public class FacultadRepositoryImpl implements FacultadRepository {

    private final FacultadJpaRepository jpaRepository;
    private final FacultadPersistenceMapper mapper;

    public FacultadRepositoryImpl(FacultadJpaRepository jpaRepository, FacultadPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Facultad guardar(Facultad facultad) {
        var jpaEntity = mapper.toJpa(facultad);
        var saved = jpaRepository.save(jpaEntity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Facultad> buscarPorId(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }


    @Override
    public Optional<Facultad> buscarPorNombre(String nombre) {
        return jpaRepository.findByNombre(nombre)
                .map(mapper::toDomain);
    }

    @Override
    public List<Facultad> listarTodas() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Facultad> listarActivas() {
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
    public boolean existePorNombre(String nombre) {
        return jpaRepository.existsByNombre(nombre);
    }
}

