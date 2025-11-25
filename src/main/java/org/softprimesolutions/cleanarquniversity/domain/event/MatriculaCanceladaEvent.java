package org.softprimesolutions.cleanarquniversity.domain.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Evento de dominio: Matrícula cancelada
 * Se dispara cuando se cancela una matrícula
 */
@Getter
@Builder
@AllArgsConstructor
public class MatriculaCanceladaEvent implements DomainEvent {

    private final String eventId;
    private final LocalDateTime occurredOn;
    private final Long matriculaId;
    private final Long estudianteId;
    private final String estudianteNombre;
    private final Long cursoId;
    private final String cursoNombre;
    private final String motivo;

    @Override
    public String getEventType() {
        return "MATRICULA_CANCELADA";
    }

    @Override
    public Long getAggregateId() {
        return matriculaId;
    }

    public static MatriculaCanceladaEvent of(
            Long matriculaId,
            Long estudianteId,
            String estudianteNombre,
            Long cursoId,
            String cursoNombre,
            String motivo) {

        return MatriculaCanceladaEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .occurredOn(LocalDateTime.now())
                .matriculaId(matriculaId)
                .estudianteId(estudianteId)
                .estudianteNombre(estudianteNombre)
                .cursoId(cursoId)
                .cursoNombre(cursoNombre)
                .motivo(motivo)
                .build();
    }
}

