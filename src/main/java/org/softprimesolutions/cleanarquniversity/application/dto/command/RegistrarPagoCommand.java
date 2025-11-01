package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.math.BigDecimal;

/**
 * DTO de comando para registrar un pago en una matrícula
 */
public class RegistrarPagoCommand {

    private Long matriculaId;
    private BigDecimal monto;
    private String moneda;  // PEN, USD, etc.
    private String metodoPago;  // EFECTIVO, TARJETA, TRANSFERENCIA, etc.
    private String referencia;  // Número de operación, voucher, etc.

    public RegistrarPagoCommand() {
        this.moneda = "PEN";  // Default: Soles peruanos
    }

    public RegistrarPagoCommand(Long matriculaId, BigDecimal monto, String metodoPago) {
        this();
        this.matriculaId = matriculaId;
        this.monto = monto;
        this.metodoPago = metodoPago;
    }

    // Constructor con double para facilidad de uso
    public RegistrarPagoCommand(Long matriculaId, double monto, String metodoPago) {
        this(matriculaId, BigDecimal.valueOf(monto), metodoPago);
    }

    // Getters y Setters
    public Long getMatriculaId() {
        return matriculaId;
    }

    public void setMatriculaId(Long matriculaId) {
        this.matriculaId = matriculaId;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }
}

