package org.softprimesolutions.cleanarquniversity.domain.exception;

import org.softprimesolutions.cleanarquniversity.shared.exception.BusinessRuleException;

public class SeccionSinCapacidadException extends BusinessRuleException {

    public SeccionSinCapacidadException(Long seccionId) {
        super(String.format("La sección con id %s no tiene capacidad disponible", seccionId));
    }

    public SeccionSinCapacidadException(String codigoSeccion) {
        super(String.format("La sección %s no tiene capacidad disponible", codigoSeccion));
    }
}

