package org.softprimesolutions.cleanarquniversity.domain.entity.event;

import org.softprimesolutions.cleanarquniversity.shared.event.DomainEvent;

import java.math.BigDecimal;

/**
 * Domain Event: MatriculaRealizadaEvent
 * Se dispara cuando un estudiante se matricula en una sección
 */
public class MatriculaRealizadaEvent extends DomainEvent {

    private final Long matriculaId;
    private final Long estudianteId;
    private final Long seccionId;
    private final BigDecimal costo;

    public MatriculaRealizadaEvent(
            Long matriculaId,
            Long estudianteId,
            Long seccionId,
            BigDecimal costo) {
        super();
        this.matriculaId = matriculaId;
        this.estudianteId = estudianteId;
        this.seccionId = seccionId;
        this.costo = costo;
    }

    public Long getMatriculaId() {
        return matriculaId;
    }

    public Long getEstudianteId() {
        return estudianteId;
    }

    public Long getSeccionId() {
        return seccionId;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    @Override
    public String toString() {
        return String.format(
            "MatriculaRealizadaEvent{matriculaId=%d, estudianteId=%d, seccionId=%d, costo=%s, eventId='%s', occurredOn=%s}",
            matriculaId, estudianteId, seccionId, costo, getEventId(), getOccurredOn()
        );
    }
}

