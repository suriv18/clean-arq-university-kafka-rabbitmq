package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.adapter;

import org.softprimesolutions.cleanarquniversity.domain.entity.Carrera;
import org.softprimesolutions.cleanarquniversity.domain.repository.CarreraRepository;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper.CarreraPersistenceMapper;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository.CarreraJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementación del repositorio de Carrera usando Spring Data JPA
 * Adapter que conecta el puerto (interface del dominio) con Spring Data
 */
@Repository
public class CarreraRepositoryImpl implements CarreraRepository {

    private final CarreraJpaRepository jpaRepository;
    private final CarreraPersistenceMapper mapper;

    public CarreraRepositoryImpl(CarreraJpaRepository jpaRepository, CarreraPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Carrera guardar(Carrera carrera) {
        var jpaEntity = mapper.toJpa(carrera);
        var saved = jpaRepository.save(jpaEntity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Carrera> buscarPorId(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }


    @Override
    public Optional<Carrera> buscarPorNombre(String nombre) {
        return jpaRepository.findByNombre(nombre)
                .map(mapper::toDomain);
    }

    @Override
    public List<Carrera> buscarPorFacultadId(Long facultadId) {
        return jpaRepository.findByFacultadId(facultadId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Carrera> listarTodas() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Carrera> listarActivas() {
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

