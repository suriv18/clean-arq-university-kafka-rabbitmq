package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.adapter;

import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;
import org.softprimesolutions.cleanarquniversity.domain.repository.EstudianteRepository;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity.EstudianteJpaEntity;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.mapper.EstudiantePersistenceMapper;
import org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository.EstudianteJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementación del repositorio de Estudiante usando Spring Data JPA
 * Adapter que conecta el puerto (interface del dominio) con Spring Data
 */
@Repository
public class EstudianteRepositoryImpl implements EstudianteRepository {

    private final EstudianteJpaRepository jpaRepository;
    private final EstudiantePersistenceMapper mapper;

    public EstudianteRepositoryImpl(EstudianteJpaRepository jpaRepository, EstudiantePersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Estudiante guardar(Estudiante estudiante) {
        EstudianteJpaEntity jpaEntity = mapper.toJpa(estudiante);
        EstudianteJpaEntity saved = jpaRepository.save(jpaEntity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Estudiante> buscarPorId(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Estudiante> buscarPorDocumentoIdentidad(DocumentoIdentidad documento) {
        return jpaRepository.findByTipoDocumentoIdAndDocumentoIdentidad(
                        documento.getTipo().getId(),
                        documento.getNumero())
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Estudiante> buscarPorEmail(Email email) {
        return jpaRepository.findByEmail(email.getValue())
                .map(mapper::toDomain);
    }

    @Override
    public List<Estudiante> buscarPorApellido(String apellido) {
        return jpaRepository.buscarPorApellido(apellido)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Estudiante> listarTodos() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Estudiante> listarActivos() {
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

