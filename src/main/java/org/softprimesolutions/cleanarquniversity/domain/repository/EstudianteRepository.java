package org.softprimesolutions.cleanarquniversity.domain.repository;

import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;

import java.util.List;
import java.util.Optional;

/**
 * Port (interfaz de puerto) del repositorio de Estudiante
 * Define las operaciones de persistencia necesarias desde la perspectiva del dominio
 * La implementación está en la capa de infraestructura
 */
public interface EstudianteRepository {

    Estudiante guardar(Estudiante estudiante);

    Optional<Estudiante> buscarPorId(Long id);

    Optional<Estudiante> buscarPorDocumentoIdentidad(DocumentoIdentidad documentoIdentidad);

    Optional<Estudiante> buscarPorEmail(Email email);

    List<Estudiante> buscarPorApellido(String apellido);

    List<Estudiante> listarTodos();

    List<Estudiante> listarActivos();

    void eliminar(Long id);

    boolean existePorDocumentoIdentidad(DocumentoIdentidad documentoIdentidad);

    boolean existePorEmail(Email email);
}

