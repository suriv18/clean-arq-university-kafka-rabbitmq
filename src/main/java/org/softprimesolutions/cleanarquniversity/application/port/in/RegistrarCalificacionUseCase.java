package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.RegistrarCalificacionCommand;
import org.softprimesolutions.cleanarquniversity.domain.entity.Calificacion;

/**
 * Puerto de Entrada: Registrar Calificación
 */
public interface RegistrarCalificacionUseCase {

    Calificacion ejecutar(RegistrarCalificacionCommand command);
}

