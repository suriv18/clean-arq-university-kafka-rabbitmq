package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Carrera;

/**
 * Puerto de Entrada: Buscar Carrera por ID
 */
public interface BuscarCarreraPorIdUseCase {

    Carrera ejecutar(Long id);
}

