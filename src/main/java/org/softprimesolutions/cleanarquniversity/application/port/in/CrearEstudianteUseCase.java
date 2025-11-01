package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearEstudianteCommand;
import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;

/**
 * Puerto de Entrada: Crear Estudiante
 */
public interface CrearEstudianteUseCase {

    Estudiante ejecutar(CrearEstudianteCommand command);
}

