package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.adapter;

import org.softprimesolutions.cleanarquniversity.domain.entity.Profesor;
import org.softprimesolutions.cleanarquniversity.domain.repository.ProfesorRepository;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper.ProfesorPersistenceMapper;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository.ProfesorJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementación del repositorio de Profesor usando Spring Data JPA
 * Adapter que conecta el puerto (interface del dominio) con Spring Data
 */
@Repository
public class ProfesorRepositoryImpl implements ProfesorRepository {

    private final ProfesorJpaRepository jpaRepository;
    private final ProfesorPersistenceMapper mapper;

    public ProfesorRepositoryImpl(ProfesorJpaRepository jpaRepository, ProfesorPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Profesor guardar(Profesor profesor) {
        var jpaEntity = mapper.toJpa(profesor);
        var saved = jpaRepository.save(jpaEntity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Profesor> buscarPorId(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Profesor> buscarPorDocumentoIdentidad(DocumentoIdentidad documento) {
        return jpaRepository.findByTipoDocumentoIdAndDocumentoIdentidad(
                        documento.getTipo().getId(),
                        documento.getNumero())
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Profesor> buscarPorEmail(Email email) {
        return jpaRepository.findByEmail(email.getValue())
                .map(mapper::toDomain);
    }

    @Override
    public List<Profesor> buscarPorEspecialidad(String especialidad) {
        return jpaRepository.buscarPorEspecialidad(especialidad)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Profesor> listarTodos() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Profesor> listarActivos() {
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
    public boolean existePorDocumentoIdentidad(DocumentoIdentidad documento) {
        return jpaRepository.existsByTipoDocumentoIdAndDocumentoIdentidad(
                documento.getTipo().getId(),
                documento.getNumero());
    }

    @Override
    public boolean existePorEmail(Email email) {
        return jpaRepository.existsByEmail(email.getValue());
    }
}

