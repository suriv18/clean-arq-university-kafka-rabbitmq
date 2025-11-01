package org.softprimesolutions.cleanarquniversity.shared.exception;

/**
 * Excepción para violaciones de reglas de negocio
 *
 * Esta excepción está en el Shared Kernel porque representa violaciones
 * genéricas de reglas de negocio aplicables a múltiples contextos
 */
public class BusinessRuleException extends DomainException {

    public BusinessRuleException(String message) {
        super(message);
    }

    public BusinessRuleException(String message, Throwable cause) {
        super(message, cause);
    }
}

