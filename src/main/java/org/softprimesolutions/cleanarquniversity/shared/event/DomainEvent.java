package org.softprimesolutions.cleanarquniversity.shared.event;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Clase base para todos los eventos de dominio
 *
 * Un Domain Event es un registro de algo que ha ocurrido en el sistema
 * que es de interés para el negocio.
 *
 * Características:
 * - Inmutable (solo getters)
 * - Contiene el momento en que ocurrió
 * - Tiene un identificador único
 * - Se nombra en tiempo pasado (ej: EstudianteCreado, MatriculaRealizada)
 */
public abstract class DomainEvent {

    private final String eventId;
    private final LocalDateTime occurredOn;

    protected DomainEvent() {
        this.eventId = UUID.randomUUID().toString();
        this.occurredOn = LocalDateTime.now();
    }

    /**
     * Identificador único del evento
     */
    public String getEventId() {
        return eventId;
    }

    /**
     * Momento en que ocurrió el evento
     */
    public LocalDateTime getOccurredOn() {
        return occurredOn;
    }

    /**
     * Nombre del tipo de evento (útil para logging y auditoría)
     */
    public String getEventType() {
        return this.getClass().getSimpleName();
    }

    @Override
    public String toString() {
        return String.format("%s{eventId='%s', occurredOn=%s}",
                getEventType(), eventId, occurredOn);
    }
}

