package org.softprimesolutions.cleanarquniversity.domain.exception;

public class EntityNotFoundException extends org.softprimesolutions.cleanarquniversity.shared.exception.EntityNotFoundException {

    public EntityNotFoundException(String entityName, Object id) {
        super(entityName, id);
    }

    public EntityNotFoundException(String message) {
        super(message);
    }
}

