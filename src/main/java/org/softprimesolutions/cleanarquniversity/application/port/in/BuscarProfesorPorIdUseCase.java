package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Profesor;

/**
 * Puerto de Entrada: Buscar Profesor por ID
 */
public interface BuscarProfesorPorIdUseCase {

    Profesor ejecutar(Long id);
}

