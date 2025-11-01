package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.RegistrarPagoCommand;
import org.softprimesolutions.cleanarquniversity.domain.entity.Pago;

/**
 * Puerto de Entrada: Registrar Pago
 */
public interface RegistrarPagoUseCase {

    Pago ejecutar(RegistrarPagoCommand command);
}

