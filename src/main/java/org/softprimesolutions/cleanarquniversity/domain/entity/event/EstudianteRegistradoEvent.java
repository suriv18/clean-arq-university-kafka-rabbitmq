package org.softprimesolutions.cleanarquniversity.domain.entity.event;

import org.softprimesolutions.cleanarquniversity.shared.event.DomainEvent;

/**
 * Domain Event: EstudianteRegistradoEvent
 * Se dispara cuando un estudiante es registrado exitosamente en el sistema
 */
public class EstudianteRegistradoEvent extends DomainEvent {

    private final Long estudianteId;
    private final String nombre;
    private final String apellido;
    private final String email;
    private final String documentoIdentidad;

    public EstudianteRegistradoEvent(
            Long estudianteId,
            String nombre,
            String apellido,
            String email,
            String documentoIdentidad) {
        super();
        this.estudianteId = estudianteId;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.documentoIdentidad = documentoIdentidad;
    }

    public Long getEstudianteId() {
        return estudianteId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getEmail() {
        return email;
    }

    public String getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    @Override
    public String toString() {
        return String.format(
                "EstudianteRegistradoEvent{estudianteId=%d, nombre='%s %s', email='%s', eventId='%s', occurredOn=%s}",
                estudianteId, nombre, apellido, email, getEventId(), getOccurredOn()
        );
    }
}