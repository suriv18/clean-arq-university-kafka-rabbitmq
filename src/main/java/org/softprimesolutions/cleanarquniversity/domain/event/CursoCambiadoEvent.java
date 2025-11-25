package org.softprimesolutions.cleanarquniversity.domain.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Evento de dominio: Cambio de curso en una matrícula
 * Se dispara cuando un estudiante cambia de curso
 */
@Getter
@Builder
@AllArgsConstructor
public class CursoCambiadoEvent implements DomainEvent {

    private final String eventId;
    private final LocalDateTime occurredOn;
    private final Long matriculaId;
    private final Long estudianteId;
    private final String estudianteNombre;
    private final Long cursoAnteriorId;
    private final String cursoAnteriorNombre;
    private final Long cursoNuevoId;
    private final String cursoNuevoNombre;
    private final String motivo;

    @Override
    public String getEventType() {
        return "CURSO_CAMBIADO";
    }

    @Override
    public Long getAggregateId() {
        return matriculaId;
    }

    public static CursoCambiadoEvent of(
            Long matriculaId,
            Long estudianteId,
            String estudianteNombre,
            Long cursoAnteriorId,
            String cursoAnteriorNombre,
            Long cursoNuevoId,
            String cursoNuevoNombre,
            String motivo) {

        return CursoCambiadoEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .occurredOn(LocalDateTime.now())
                .matriculaId(matriculaId)
                .estudianteId(estudianteId)
                .estudianteNombre(estudianteNombre)
                .cursoAnteriorId(cursoAnteriorId)
                .cursoAnteriorNombre(cursoAnteriorNombre)
                .cursoNuevoId(cursoNuevoId)
                .cursoNuevoNombre(cursoNuevoNombre)
                .motivo(motivo)
                .build();
    }
}

