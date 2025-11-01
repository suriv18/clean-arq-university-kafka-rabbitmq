package org.softprimesolutions.cleanarquniversity.application.mapper;

import org.softprimesolutions.cleanarquniversity.application.dto.response.PagoResponse;
import org.softprimesolutions.cleanarquniversity.domain.entity.Pago;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre Pago (dominio) y PagoResponse (DTO)
 */
@Component
public class PagoMapper {

    public PagoResponse toResponse(Pago pago) {
        if (pago == null) {
            return null;
        }

        PagoResponse response = new PagoResponse();
        response.setId(pago.getId());
        response.setFechaPago(pago.getFechaPago());
        response.setMonto(pago.getMonto().getMonto());
        response.setMoneda(pago.getMonto().getMoneda());
        response.setMetodoPago(pago.getMetodoPago());
        response.setReferencia(pago.getReferencia());
        response.setEstado(pago.getEstado().name());
        response.setFechaRegistro(pago.getFechaRegistro());

        return response;
    }
}