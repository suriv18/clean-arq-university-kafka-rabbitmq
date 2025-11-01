package org.softprimesolutions.cleanarquniversity.domain.exception;

import org.softprimesolutions.cleanarquniversity.shared.exception.BusinessRuleException;

public class MatriculaNoPagadaException extends BusinessRuleException {

    public MatriculaNoPagadaException(Long matriculaId) {
        super(String.format("No se puede calificar la matrícula %s porque no está completamente pagada", matriculaId));
    }

    public MatriculaNoPagadaException() {
        super("No se puede calificar una matrícula que no está completamente pagada");
    }
}

