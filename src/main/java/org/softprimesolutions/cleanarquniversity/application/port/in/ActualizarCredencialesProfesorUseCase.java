package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.ActualizarCredencialesProfesorCommand;

/**
 * Puerto de Entrada: Actualizar Credenciales de Profesor
 */
public interface ActualizarCredencialesProfesorUseCase {

    void ejecutar(ActualizarCredencialesProfesorCommand command);
}

