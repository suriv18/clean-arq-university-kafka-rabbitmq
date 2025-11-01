package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;

/**
 * Puerto de Entrada: Buscar Sección por ID
 */
public interface BuscarSeccionPorIdUseCase {

    Seccion ejecutar(Long id);
}

