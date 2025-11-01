package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearFacultadCommand;
import org.softprimesolutions.cleanarquniversity.domain.entity.Facultad;

/**
 * Puerto de Entrada: Crear Facultad
 */
public interface CrearFacultadUseCase {

    Facultad ejecutar(CrearFacultadCommand command);
}

