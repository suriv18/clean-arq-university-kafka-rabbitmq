package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.ReincorporarEstudianteCommand;

/**
 * Puerto de Entrada: Reincorporar Estudiante
 */
public interface ReincorporarEstudianteUseCase {

    void ejecutar(ReincorporarEstudianteCommand command);
}


