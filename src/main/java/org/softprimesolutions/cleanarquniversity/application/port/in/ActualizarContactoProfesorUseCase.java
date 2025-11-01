package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.ActualizarContactoProfesorCommand;

/**
 * Puerto de Entrada: Actualizar Contacto de Profesor
 */
public interface ActualizarContactoProfesorUseCase {

    void ejecutar(ActualizarContactoProfesorCommand command);
}

