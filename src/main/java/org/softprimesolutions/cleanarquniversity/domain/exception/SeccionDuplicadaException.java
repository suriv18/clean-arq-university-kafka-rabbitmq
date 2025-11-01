package org.softprimesolutions.cleanarquniversity.domain.exception;

import org.softprimesolutions.cleanarquniversity.shared.exception.BusinessRuleException;

public class SeccionDuplicadaException extends BusinessRuleException {

    public SeccionDuplicadaException(String codigoSeccion, String periodo) {
        super(String.format("Ya existe una sección con código %s para el periodo %s", codigoSeccion, periodo));
    }

    public SeccionDuplicadaException(String mensaje) {
        super(mensaje);
    }
}

