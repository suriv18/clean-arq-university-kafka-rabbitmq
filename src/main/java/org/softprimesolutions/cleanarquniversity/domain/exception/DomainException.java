package org.softprimesolutions.cleanarquniversity.domain.exception;

public class DomainException extends org.softprimesolutions.cleanarquniversity.shared.exception.DomainException {

    public DomainException(String message) {
        super(message);
    }

    public DomainException(String message, Throwable cause) {
        super(message, cause);
    }
}

