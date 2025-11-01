package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Curso;

/**
 * Puerto de Entrada: Buscar Curso por ID
 */
public interface BuscarCursoPorIdUseCase {

    Curso ejecutar(Long id);
}

