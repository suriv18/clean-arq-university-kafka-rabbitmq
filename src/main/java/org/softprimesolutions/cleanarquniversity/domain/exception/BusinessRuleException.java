package org.softprimesolutions.cleanarquniversity.domain.exception;

public class BusinessRuleException extends org.softprimesolutions.cleanarquniversity.shared.exception.BusinessRuleException {

    public BusinessRuleException(String message) {
        super(message);
    }

    public BusinessRuleException(String message, Throwable cause) {
        super(message, cause);
    }
}

