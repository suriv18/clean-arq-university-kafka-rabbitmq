package org.softprimesolutions.cleanarquniversity.domain.event;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Interfaz base para todos los eventos de dominio
 * Sigue el patrón Domain Event de DDD
 */
public interface DomainEvent {

    /**
     * Identificador único del evento
     */
    String getEventId();

    /**
     * Tipo de evento
     */
    String getEventType();

    /**
     * Fecha y hora en que ocurrió el evento
     */
    LocalDateTime getOccurredOn();

    /**
     * ID de la entidad agregada que generó el evento
     */
    Long getAggregateId();

    /**
     * Versión del evento (para evolución del schema)
     */
    default String getVersion() {
        return "1.0";
    }
}

