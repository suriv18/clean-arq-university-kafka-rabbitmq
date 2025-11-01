package org.softprimesolutions.cleanarquniversity.shared.exception;

/**
 * Excepción base para todas las excepciones del dominio
 * Las excepciones de dominio representan violaciones de reglas de negocio
 *
 * Esta clase está en el Shared Kernel porque es usada por todos los bounded contexts
 */
public class DomainException extends RuntimeException {

    public DomainException(String message) {
        super(message);
    }

    public DomainException(String message, Throwable cause) {
        super(message, cause);
    }
}

