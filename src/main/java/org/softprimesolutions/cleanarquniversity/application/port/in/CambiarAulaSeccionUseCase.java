package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.CambiarAulaSeccionCommand;

/**
 * Puerto de Entrada: Cambiar Aula de Sección
 */
public interface CambiarAulaSeccionUseCase {

    void ejecutar(CambiarAulaSeccionCommand command);
}

