package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.AnularMatriculaCommand;

/**
 * Puerto de Entrada: Anular Matrícula
 */
public interface AnularMatriculaUseCase {

    void ejecutar(AnularMatriculaCommand command);
}


