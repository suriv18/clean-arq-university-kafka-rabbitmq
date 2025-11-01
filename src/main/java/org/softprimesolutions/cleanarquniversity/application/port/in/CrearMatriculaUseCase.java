package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearMatriculaCommand;
import org.softprimesolutions.cleanarquniversity.domain.entity.Matricula;

/**
 * Puerto de Entrada: Crear Matrícula
 */
public interface CrearMatriculaUseCase {

    Matricula ejecutar(CrearMatriculaCommand command);
}