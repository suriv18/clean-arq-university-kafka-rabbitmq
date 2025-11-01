package org.softprimesolutions.cleanarquniversity.domain.entity.event;

import org.softprimesolutions.cleanarquniversity.shared.event.DomainEvent;

/**
 * Evento de dominio: Estudiante Creado
 * Se dispara cuando un nuevo estudiante es registrado en el sistema
 */
public class EstudianteCreatedEvent extends DomainEvent {

    private final Long estudianteId;
    private final String nombre;
    private final String apellido;
    private final String email;

    public EstudianteCreatedEvent(Long estudianteId, String nombre, String apellido, String email) {
        super();
        this.estudianteId = estudianteId;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
    }

    // El método getEventType() se hereda de DomainEvent y devuelve "EstudianteCreatedEvent"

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
}

