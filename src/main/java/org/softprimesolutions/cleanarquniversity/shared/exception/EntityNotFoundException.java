package org.softprimesolutions.cleanarquniversity.shared.exception;

/**
 * Excepción cuando una entidad no es encontrada
 *
 * Esta excepción está en el Shared Kernel porque es usada por todos
 * los repositorios y casos de uso del sistema
 */
public class EntityNotFoundException extends DomainException {

    public EntityNotFoundException(String entityName, Object id) {
        super(String.format("La entidad %s con id %s no fue encontrada", entityName, id));
    }

    public EntityNotFoundException(String message) {
        super(message);
    }
}

