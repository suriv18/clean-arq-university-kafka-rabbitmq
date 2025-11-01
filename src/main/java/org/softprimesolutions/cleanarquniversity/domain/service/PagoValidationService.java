package org.softprimesolutions.cleanarquniversity.domain.service;

import org.softprimesolutions.cleanarquniversity.domain.entity.Matricula;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Dinero;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Domain Service: Validación de Pagos
 *
 * Contiene lógica de validación relacionada con pagos de matrícula
 * Este servicio pertenece a la capa de dominio porque contiene reglas de negocio
 */
@Service
public class PagoValidationService {

    /**
     * Valida si se puede aplicar un fraccionamiento de pago
     *
     * @param matricula La matrícula a fraccionar
     * @param numeroCuotas Número de cuotas solicitadas
     */
    public void validarFraccionamientoPago(Matricula matricula, int numeroCuotas) {
        final int MAX_CUOTAS = 6;
        final BigDecimal MONTO_MINIMO_FRACCIONAMIENTO = new BigDecimal("500.00");
        final BigDecimal CUOTA_MINIMA = new BigDecimal("100.00");

        // Validar número de cuotas
        if (numeroCuotas < 2 || numeroCuotas > MAX_CUOTAS) {
            throw new BusinessRuleException(
                "El fraccionamiento debe ser entre 2 y " + MAX_CUOTAS + " cuotas"
            );
        }

        // Validar que la matrícula no esté pagada
        if (matricula.estaPagada()) {
            throw new BusinessRuleException(
                "No se puede fraccionar una matrícula que ya está pagada"
            );
        }

        // Validar que la matrícula esté activa
        if (!matricula.estaActiva()) {
            throw new BusinessRuleException(
                "No se puede fraccionar una matrícula anulada"
            );
        }

        // Validar monto mínimo para fraccionamiento
        BigDecimal costoTotal = matricula.getCosto().getMonto();
        if (costoTotal.compareTo(MONTO_MINIMO_FRACCIONAMIENTO) < 0) {
            throw new BusinessRuleException(
                "El costo debe ser al menos S/. " + MONTO_MINIMO_FRACCIONAMIENTO +
                " para poder fraccionarse"
            );
        }

        // Validar que cada cuota sea razonable
        BigDecimal cuotaCalculada = costoTotal.divide(
            BigDecimal.valueOf(numeroCuotas),
            2,
            BigDecimal.ROUND_HALF_UP
        );

        if (cuotaCalculada.compareTo(CUOTA_MINIMA) < 0) {
            throw new BusinessRuleException(
                "Cada cuota debe ser al menos S/. " + CUOTA_MINIMA +
                ". Con " + numeroCuotas + " cuotas, cada una sería S/. " + cuotaCalculada
            );
        }
    }

    /**
     * Valida si se puede aplicar un descuento a la matrícula
     *
     * @param matricula La matrícula
     * @param porcentajeDescuento Porcentaje de descuento (0-100)
     * @param tipoDescuento Tipo de descuento (BECA, MERITO, HERMANOS, etc.)
     */
    public void validarDescuento(
            Matricula matricula,
            BigDecimal porcentajeDescuento,
            String tipoDescuento) {

        final BigDecimal MAX_DESCUENTO_GENERAL = new BigDecimal("50");
        final BigDecimal MAX_DESCUENTO_BECA = new BigDecimal("100");

        // Validar que la matrícula no esté pagada
        if (matricula.estaPagada()) {
            throw new BusinessRuleException(
                "No se puede aplicar descuento a una matrícula ya pagada"
            );
        }

        // Validar que la matrícula esté activa
        if (!matricula.estaActiva()) {
            throw new BusinessRuleException(
                "No se puede aplicar descuento a una matrícula anulada"
            );
        }

        // Validar porcentaje de descuento
        if (porcentajeDescuento.compareTo(BigDecimal.ZERO) <= 0 ||
            porcentajeDescuento.compareTo(new BigDecimal("100")) > 0) {
            throw new BusinessRuleException(
                "El porcentaje de descuento debe estar entre 1% y 100%"
            );
        }

        // Validar límites según tipo de descuento
        if (tipoDescuento.equalsIgnoreCase("BECA")) {
            if (porcentajeDescuento.compareTo(MAX_DESCUENTO_BECA) > 0) {
                throw new BusinessRuleException(
                    "El descuento por beca no puede exceder el 100%"
                );
            }
        } else {
            if (porcentajeDescuento.compareTo(MAX_DESCUENTO_GENERAL) > 0) {
                throw new BusinessRuleException(
                    "El descuento tipo " + tipoDescuento +
                    " no puede exceder el 50%. Para descuentos mayores, usar tipo BECA"
                );
            }
        }
    }

    /**
     * Valida si se puede registrar un pago extemporáneo (con mora)
     *
     * @param matricula La matrícula
     * @param fechaLimitePago Fecha límite de pago
     */
    public void validarPagoExtemporaneo(Matricula matricula, LocalDate fechaLimitePago) {
        LocalDate hoy = LocalDate.now();

        // Verificar que efectivamente es extemporáneo
        if (!hoy.isAfter(fechaLimitePago)) {
            throw new BusinessRuleException(
                "No es necesario registrar como pago extemporáneo. " +
                "La fecha límite es " + fechaLimitePago
            );
        }

        // Validar que la matrícula esté activa
        if (!matricula.estaActiva()) {
            throw new BusinessRuleException(
                "No se puede registrar pago en una matrícula anulada"
            );
        }

        // Calcular mora (regla de negocio: 2% por mes de atraso)
        long diasAtraso = java.time.temporal.ChronoUnit.DAYS.between(fechaLimitePago, hoy);
        if (diasAtraso > 365) {
            throw new BusinessRuleException(
                "No se pueden registrar pagos con más de 1 año de atraso. " +
                "Contacte con administración."
            );
        }
    }

    /**
     * Calcula el monto de mora por atraso en el pago
     *
     * @param costoOriginal Costo original de la matrícula
     * @param fechaLimitePago Fecha límite de pago
     * @return Monto de mora a cobrar
     */
    public Dinero calcularMora(Dinero costoOriginal, LocalDate fechaLimitePago) {
        LocalDate hoy = LocalDate.now();

        if (!hoy.isAfter(fechaLimitePago)) {
            return new Dinero(BigDecimal.ZERO); // No hay mora
        }

        // Calcular meses de atraso (redondeando hacia arriba)
        long diasAtraso = java.time.temporal.ChronoUnit.DAYS.between(fechaLimitePago, hoy);
        long mesesAtraso = (diasAtraso / 30) + 1;

        // Mora: 2% por mes sobre el costo original
        BigDecimal porcentajeMora = new BigDecimal("0.02").multiply(BigDecimal.valueOf(mesesAtraso));
        BigDecimal montoMora = costoOriginal.getMonto().multiply(porcentajeMora);

        return new Dinero(montoMora);
    }

    /**
     * Valida que un pago sea coherente con el saldo pendiente
     *
     * @param matricula La matrícula
     * @param montoPago Monto del pago a registrar
     */
    public void validarMontoPago(Matricula matricula, Dinero montoPago) {
        Dinero saldoPendiente = matricula.calcularSaldoPendiente();

        // El pago no puede ser mayor al saldo pendiente
        if (montoPago.esMayorQue(saldoPendiente)) {
            throw new BusinessRuleException(
                "El monto del pago (S/. " + montoPago.getMonto() +
                ") no puede ser mayor al saldo pendiente (S/. " + saldoPendiente.getMonto() + ")"
            );
        }

        // El pago debe ser al menos 10% del saldo (evitar pagos insignificantes)
        BigDecimal pagoMinimo = saldoPendiente.getMonto().multiply(new BigDecimal("0.10"));
        if (montoPago.getMonto().compareTo(pagoMinimo) < 0 &&
            !montoPago.getMonto().equals(saldoPendiente.getMonto())) {
            throw new BusinessRuleException(
                "El pago debe ser al menos el 10% del saldo pendiente (S/. " + pagoMinimo + ") " +
                "o el saldo completo (S/. " + saldoPendiente.getMonto() + ")"
            );
        }
    }
}

