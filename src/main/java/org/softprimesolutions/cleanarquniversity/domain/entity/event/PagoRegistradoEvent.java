package org.softprimesolutions.cleanarquniversity.domain.entity.event;

import org.softprimesolutions.cleanarquniversity.shared.event.DomainEvent;

import java.math.BigDecimal;

/**
 * Domain Event: PagoRegistradoEvent
 * Se dispara cuando se registra un pago para una matrícula
 */
public class PagoRegistradoEvent extends DomainEvent {

    private final Long matriculaId;
    private final Long estudianteId;
    private final BigDecimal monto;
    private final String metodoPago;

    public PagoRegistradoEvent(
            Long matriculaId,
            Long estudianteId,
            BigDecimal monto,
            String metodoPago) {
        super();
        this.matriculaId = matriculaId;
        this.estudianteId = estudianteId;
        this.monto = monto;
        this.metodoPago = metodoPago;
    }

    public Long getMatriculaId() {
        return matriculaId;
    }

    public Long getEstudianteId() {
        return estudianteId;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    @Override
    public String toString() {
        return String.format(
            "PagoRegistradoEvent{matriculaId=%d, estudianteId=%d, monto=%s, metodoPago='%s', eventId='%s', occurredOn=%s}",
            matriculaId, estudianteId, monto, metodoPago, getEventId(), getOccurredOn()
        );
    }
}

