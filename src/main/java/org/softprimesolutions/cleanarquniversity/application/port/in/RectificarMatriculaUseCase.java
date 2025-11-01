package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.RectificarMatriculaCommand;

/**
 * Puerto de Entrada: Rectificar Matrícula
 */
public interface RectificarMatriculaUseCase {

    void ejecutar(RectificarMatriculaCommand command);
}

