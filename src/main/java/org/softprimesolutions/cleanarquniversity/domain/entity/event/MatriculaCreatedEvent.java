package org.softprimesolutions.cleanarquniversity.domain.entity.event;

import org.softprimesolutions.cleanarquniversity.shared.event.DomainEvent;

import java.math.BigDecimal;

/**
 * Evento de dominio: Matrícula Creada
 * Se dispara cuando un estudiante se matricula en una sección
 */
public class MatriculaCreatedEvent extends DomainEvent {

    private final Long matriculaId;
    private final Long estudianteId;
    private final Long seccionId;
    private final BigDecimal costo;

    public MatriculaCreatedEvent(Long matriculaId, Long estudianteId, Long seccionId, BigDecimal costo) {
        super();
        this.matriculaId = matriculaId;
        this.estudianteId = estudianteId;
        this.seccionId = seccionId;
        this.costo = costo;
    }

    // El método getEventType() se hereda de DomainEvent y devuelve "MatriculaCreatedEvent"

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
}

