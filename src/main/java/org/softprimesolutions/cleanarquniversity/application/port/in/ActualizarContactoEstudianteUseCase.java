package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.ActualizarContactoEstudianteCommand;

/**
 * Puerto de Entrada: Actualizar Contacto de Estudiante
 */
public interface ActualizarContactoEstudianteUseCase {

    void ejecutar(ActualizarContactoEstudianteCommand command);
}