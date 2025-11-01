package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearProfesorCommand;
import org.softprimesolutions.cleanarquniversity.domain.entity.Profesor;

/**
 * Puerto de Entrada: Crear Profesor
 */
public interface CrearProfesorUseCase {

    Profesor ejecutar(CrearProfesorCommand command);
}