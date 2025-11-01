package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.ActualizarDisponibilidadProfesorCommand;

/**
 * Puerto de Entrada: Actualizar Disponibilidad de Profesor
 */
public interface ActualizarDisponibilidadProfesorUseCase {

    void ejecutar(ActualizarDisponibilidadProfesorCommand command);
}

