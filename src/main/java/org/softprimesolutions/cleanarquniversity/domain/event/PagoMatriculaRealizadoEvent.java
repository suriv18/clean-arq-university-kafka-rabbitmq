package org.softprimesolutions.cleanarquniversity.domain.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Evento de dominio: Pago de matrícula realizado
 * Se dispara cuando se registra un pago
 */
@Getter
@Builder
@AllArgsConstructor
public class PagoMatriculaRealizadoEvent implements DomainEvent {

    private final String eventId;
    private final LocalDateTime occurredOn;
    private final Long matriculaId;
    private final Long estudianteId;
    private final String estudianteNombre;
    private final BigDecimal monto;
    private final String metodoPago;
    private final String numeroTransaccion;

    @Override
    public String getEventType() {
        return "PAGO_MATRICULA_REALIZADO";
    }

    @Override
    public Long getAggregateId() {
        return matriculaId;
    }

    public static PagoMatriculaRealizadoEvent of(
            Long matriculaId,
            Long estudianteId,
            String estudianteNombre,
            BigDecimal monto,
            String metodoPago,
            String numeroTransaccion) {

        return PagoMatriculaRealizadoEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .occurredOn(LocalDateTime.now())
                .matriculaId(matriculaId)
                .estudianteId(estudianteId)
                .estudianteNombre(estudianteNombre)
                .monto(monto)
                .metodoPago(metodoPago)
                .numeroTransaccion(numeroTransaccion)
                .build();
    }
}

