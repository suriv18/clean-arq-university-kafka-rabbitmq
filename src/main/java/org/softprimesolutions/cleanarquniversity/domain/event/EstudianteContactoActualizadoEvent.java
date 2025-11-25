package org.softprimesolutions.cleanarquniversity.domain.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Evento de dominio: Contacto de estudiante actualizado
 * Se dispara cuando un estudiante actualiza su información de contacto
 */
@Getter
@Builder
@AllArgsConstructor
public class EstudianteContactoActualizadoEvent implements DomainEvent {

    private final String eventId;
    private final LocalDateTime occurredOn;
    private final Long estudianteId;
    private final String estudianteNombre;
    private final String emailAnterior;
    private final String emailNuevo;
    private final String telefonoNuevo;
    private final String direccionNueva;

    @Override
    public String getEventType() {
        return "ESTUDIANTE_CONTACTO_ACTUALIZADO";
    }

    @Override
    public Long getAggregateId() {
        return estudianteId;
    }

    public static EstudianteContactoActualizadoEvent of(
            Long estudianteId,
            String estudianteNombre,
            String emailAnterior,
            String emailNuevo,
            String telefonoNuevo,
            String direccionNueva) {

        return EstudianteContactoActualizadoEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .occurredOn(LocalDateTime.now())
                .estudianteId(estudianteId)
                .estudianteNombre(estudianteNombre)
                .emailAnterior(emailAnterior)
                .emailNuevo(emailNuevo)
                .telefonoNuevo(telefonoNuevo)
                .direccionNueva(direccionNueva)
                .build();
    }
}

