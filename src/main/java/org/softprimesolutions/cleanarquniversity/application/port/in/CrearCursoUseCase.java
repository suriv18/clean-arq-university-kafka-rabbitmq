package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearCursoCommand;
import org.softprimesolutions.cleanarquniversity.domain.entity.Curso;

/**
 * Puerto de Entrada: Crear Curso
 */
public interface CrearCursoUseCase {

    Curso ejecutar(CrearCursoCommand command);
}

