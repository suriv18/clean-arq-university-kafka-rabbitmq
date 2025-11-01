package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Facultad;

/**
 * Puerto de Entrada: Buscar Facultad por ID
 */
public interface BuscarFacultadPorIdUseCase {

    Facultad ejecutar(Long id);
}