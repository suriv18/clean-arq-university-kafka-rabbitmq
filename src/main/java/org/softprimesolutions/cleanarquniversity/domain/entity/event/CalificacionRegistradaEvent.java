package org.softprimesolutions.cleanarquniversity.domain.entity.event;

import org.softprimesolutions.cleanarquniversity.shared.event.DomainEvent;

import java.math.BigDecimal;

/**
 * Domain Event: CalificacionRegistradaEvent
 * Se dispara cuando se registra una calificación para una matrícula
 */
public class CalificacionRegistradaEvent extends DomainEvent {

    private final Long matriculaId;
    private final Long estudianteId;
    private final Long seccionId;
    private final BigDecimal nota;
    private final boolean aprobado;

    public CalificacionRegistradaEvent(
            Long matriculaId,
            Long estudianteId,
            Long seccionId,
            BigDecimal nota,
            boolean aprobado) {
        super();
        this.matriculaId = matriculaId;
        this.estudianteId = estudianteId;
        this.seccionId = seccionId;
        this.nota = nota;
        this.aprobado = aprobado;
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

    public BigDecimal getNota() {
        return nota;
    }

    public boolean isAprobado() {
        return aprobado;
    }

    @Override
    public String toString() {
        return String.format(
            "CalificacionRegistradaEvent{matriculaId=%d, estudianteId=%d, seccionId=%d, nota=%s, aprobado=%s, eventId='%s', occurredOn=%s}",
            matriculaId, estudianteId, seccionId, nota, aprobado, getEventId(), getOccurredOn()
        );
    }
}


