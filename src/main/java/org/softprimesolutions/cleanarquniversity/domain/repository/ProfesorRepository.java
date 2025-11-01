package org.softprimesolutions.cleanarquniversity.domain.repository;

import org.softprimesolutions.cleanarquniversity.domain.entity.Profesor;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;

import java.util.List;
import java.util.Optional;

/**
 * Port (interfaz de puerto) del repositorio de Profesor
 */
public interface ProfesorRepository {

    Profesor guardar(Profesor profesor);

    Optional<Profesor> buscarPorId(Long id);

    Optional<Profesor> buscarPorDocumentoIdentidad(DocumentoIdentidad documentoIdentidad);

    Optional<Profesor> buscarPorEmail(Email email);

    List<Profesor> buscarPorEspecialidad(String especialidad);

    List<Profesor> listarTodos();

    List<Profesor> listarActivos();

    void eliminar(Long id);

    boolean existePorDocumentoIdentidad(DocumentoIdentidad documentoIdentidad);

    boolean existePorEmail(Email email);
}


