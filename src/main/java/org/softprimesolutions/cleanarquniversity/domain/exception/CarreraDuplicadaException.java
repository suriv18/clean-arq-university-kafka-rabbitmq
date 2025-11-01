package org.softprimesolutions.cleanarquniversity.domain.exception;

import org.softprimesolutions.cleanarquniversity.shared.exception.BusinessRuleException;

/**
 * Excepción cuando se intenta agregar una carrera duplicada
 */
public class CarreraDuplicadaException extends BusinessRuleException {


    public CarreraDuplicadaException(String mensaje) {
        super(mensaje);
    }
}

