package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.ActualizarCalificacionCommand;

/**
 * Puerto de Entrada: Actualizar Calificación
 */
public interface ActualizarCalificacionUseCase {

    void ejecutar(ActualizarCalificacionCommand command);
}

