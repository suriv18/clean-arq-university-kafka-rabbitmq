package org.softprimesolutions.cleanarquniversity.domain.exception;

import org.softprimesolutions.cleanarquniversity.shared.exception.BusinessRuleException;

/**
 * Excepción lanzada cuando un pago es inválido o no puede ser procesado
 */
public class PagoInvalidoException extends BusinessRuleException {

    public PagoInvalidoException(String mensaje) {
        super(mensaje);
    }

    public PagoInvalidoException(String mensaje, Throwable cause) {
        super(mensaje, cause);
    }
}


