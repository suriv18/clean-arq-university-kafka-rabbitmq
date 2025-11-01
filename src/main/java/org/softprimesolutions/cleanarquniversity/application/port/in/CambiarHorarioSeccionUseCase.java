package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.CambiarHorarioSeccionCommand;

/**
 * Puerto de Entrada: Cambiar Horario de Sección
 */
public interface CambiarHorarioSeccionUseCase {

    void ejecutar(CambiarHorarioSeccionCommand command);
}

