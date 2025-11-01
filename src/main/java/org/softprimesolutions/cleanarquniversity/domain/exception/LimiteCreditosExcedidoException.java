package org.softprimesolutions.cleanarquniversity.domain.exception;

import org.softprimesolutions.cleanarquniversity.shared.exception.BusinessRuleException;

/**
 * Excepción lanzada cuando se excede el límite de créditos permitido
 */
public class LimiteCreditosExcedidoException extends BusinessRuleException {

    public LimiteCreditosExcedidoException(int creditosActuales, int creditosMaximos) {
        super(String.format(
            "Se excedería el límite de créditos permitido. Créditos actuales: %d, Máximo permitido: %d",
            creditosActuales, creditosMaximos
        ));
    }

    public LimiteCreditosExcedidoException(String mensaje) {
        super(mensaje);
    }
}

