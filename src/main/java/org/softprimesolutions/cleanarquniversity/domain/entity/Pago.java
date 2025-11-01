package org.softprimesolutions.cleanarquniversity.domain.entity;

import org.softprimesolutions.cleanarquniversity.domain.valueobject.Dinero;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad: Pago
 * Representa un pago asociado a una matrícula
 * Es parte del agregado Matricula (NO tiene identidad independiente fuera de Matricula)
 *
 * DDD: Los pagos son gestionados por la Matrícula, formando parte del mismo
 * límite transaccional. No puede existir un pago sin una matrícula.
 */
public class Pago extends BaseEntity<Long> {

    private LocalDate fechaPago;
    private Dinero monto;
    private String metodoPago;
    private String referencia;
    private EstadoPago estado;
    private LocalDateTime fechaRegistro;

    private Pago() {
        this.fechaRegistro = LocalDateTime.now();
        this.fechaPago = LocalDate.now();
        this.estado = EstadoPago.PROCESADO;
    }

    public static Pago crear(Dinero monto, String metodoPago) {
        Pago pago = new Pago();
        pago.validarMonto(monto);
        pago.validarMetodoPago(metodoPago);

        pago.monto = monto;
        pago.metodoPago = metodoPago;

        return pago;
    }

    public void agregarReferencia(String referencia) {
        this.referencia = referencia;
    }

    public void marcarComoPendiente() {
        this.estado = EstadoPago.PENDIENTE;
    }

    public void procesar() {
        if (this.estado == EstadoPago.RECHAZADO) {
            throw new IllegalStateException("No se puede procesar un pago rechazado");
        }
        this.estado = EstadoPago.PROCESADO;
    }

    public void rechazar() {
        this.estado = EstadoPago.RECHAZADO;
    }

    private void validarMonto(Dinero monto) {
        if (monto == null) {
            throw new IllegalArgumentException("El monto es obligatorio");
        }
        if (monto.esMenorOIgualQue(new Dinero(0.0))) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }
    }

    private void validarMetodoPago(String metodoPago) {
        if (metodoPago == null || metodoPago.trim().isEmpty()) {
            throw new IllegalArgumentException("El método de pago es obligatorio");
        }
    }

    // Getters
    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public Dinero getMonto() {
        return monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public String getReferencia() {
        return referencia;
    }

    public EstadoPago getEstado() {
        return estado;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    // Enum para estado de pago
    public enum EstadoPago {
        PENDIENTE,
        PROCESADO,
        RECHAZADO
    }
}


