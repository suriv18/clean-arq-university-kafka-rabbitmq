package org.softprimesolutions.cleanarquniversity.domain.exception;

import org.softprimesolutions.cleanarquniversity.shared.exception.BusinessRuleException;

/**
 * Excepción lanzada cuando se intenta realizar una operación con un conflicto de horario
 */
public class ConflictoHorarioException extends BusinessRuleException {

    public ConflictoHorarioException(String mensaje) {
        super(mensaje);
    }

    public ConflictoHorarioException(String entidad, String horario, String dias) {
        super(String.format(
                "%s ya tiene una asignación en el horario %s los días %s",
                entidad, horario, dias
        ));
    }
}