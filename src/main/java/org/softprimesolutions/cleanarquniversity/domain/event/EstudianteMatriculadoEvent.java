package org.softprimesolutions.cleanarquniversity.domain.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Evento de dominio: Estudiante matriculado en un curso
 * Se dispara cuando un estudiante se matricula exitosamente
 */
@Getter
@Builder
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class EstudianteMatriculadoEvent implements DomainEvent {

    private final String eventId;
    private final LocalDateTime occurredOn;
    private final Long matriculaId;
    private final Long estudianteId;
    private final String estudianteNombre;
    private final String estudianteEmail;
    private final Long cursoId;
    private final String cursoNombre;
    private final String seccionCodigo;

    @Override
    public String getEventType() {
        return "ESTUDIANTE_MATRICULADO";
    }

    @Override
    public Long getAggregateId() {
        return matriculaId;
    }

    public static EstudianteMatriculadoEvent of(
            Long matriculaId,
            Long estudianteId,
            String estudianteNombre,
            String estudianteEmail,
            Long cursoId,
            String cursoNombre,
            String seccionCodigo) {

        return EstudianteMatriculadoEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .occurredOn(LocalDateTime.now())
                .matriculaId(matriculaId)
                .estudianteId(estudianteId)
                .estudianteNombre(estudianteNombre)
                .estudianteEmail(estudianteEmail)
                .cursoId(cursoId)
                .cursoNombre(cursoNombre)
                .seccionCodigo(seccionCodigo)
                .build();
    }
}

