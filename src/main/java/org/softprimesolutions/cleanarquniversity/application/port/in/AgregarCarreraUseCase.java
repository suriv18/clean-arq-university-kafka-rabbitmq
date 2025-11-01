package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.AgregarCarreraCommand;
import org.softprimesolutions.cleanarquniversity.domain.entity.Carrera;

/**
 * Puerto de Entrada: Agregar Carrera
 */
public interface AgregarCarreraUseCase {

    Carrera ejecutar(AgregarCarreraCommand command);
}

