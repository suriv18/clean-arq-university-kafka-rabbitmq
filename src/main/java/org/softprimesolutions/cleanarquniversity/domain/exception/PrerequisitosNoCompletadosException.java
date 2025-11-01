package org.softprimesolutions.cleanarquniversity.domain.exception;

import org.softprimesolutions.cleanarquniversity.shared.exception.BusinessRuleException;

/**
 * Excepción lanzada cuando un estudiante no cumple con los prerequisitos para matricularse
 */
public class PrerequisitosNoCompletadosException extends BusinessRuleException {

    public PrerequisitosNoCompletadosException(String cursoNombre, String prerequisitoNombre) {
        super(String.format(
            "No se puede matricular en '%s' porque no ha aprobado el prerequisito '%s'",
            cursoNombre, prerequisitoNombre
        ));
    }

    public PrerequisitosNoCompletadosException(String mensaje) {
        super(mensaje);
    }
}

