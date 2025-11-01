package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.AgregarSeccionCommand;
import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;

/**
 * Puerto de Entrada: Agregar Sección
 */
public interface AgregarSeccionUseCase {

    Seccion ejecutar(AgregarSeccionCommand command);
}


