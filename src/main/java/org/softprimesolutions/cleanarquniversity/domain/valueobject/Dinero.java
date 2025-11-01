package org.softprimesolutions.cleanarquniversity.domain.valueobject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Value Object para Dinero/Monto
 * Encapsula valores monetarios con validaciones
 */
public class Dinero {

    private final BigDecimal monto;
    private final String moneda;

    // Constructor adicional para compatibilidad
    public Dinero(double monto) {
        this(BigDecimal.valueOf(monto), "PEN");
    }

    public Dinero(BigDecimal monto) {
        this(monto, "PEN"); // Por defecto, soles peruanos
    }

    public Dinero(BigDecimal monto, String moneda) {
        if (monto == null) {
            throw new IllegalArgumentException("El monto no puede ser nulo");
        }

        if (monto.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo: " + monto);
        }

        if (moneda == null || moneda.trim().isEmpty()) {
            throw new IllegalArgumentException("La moneda no puede ser nula o vacía");
        }

        // Validar que tenga máximo 2 decimales
        if (monto.scale() > 2) {
            throw new IllegalArgumentException("El monto no puede tener más de 2 decimales: " + monto);
        }

        this.monto = monto.setScale(2, RoundingMode.HALF_UP);
        this.moneda = moneda.trim().toUpperCase();
    }

    public static Dinero cero() {
        return new Dinero(BigDecimal.ZERO);
    }

    public static Dinero crear(double monto) {
        return new Dinero(BigDecimal.valueOf(monto));
    }

    public Dinero sumar(Dinero otro) {
        validarMismaMoneda(otro);
        return new Dinero(this.monto.add(otro.monto), this.moneda);
    }

    public Dinero restar(Dinero otro) {
        validarMismaMoneda(otro);
        BigDecimal resultado = this.monto.subtract(otro.monto);
        if (resultado.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El resultado no puede ser negativo");
        }
        return new Dinero(resultado, this.moneda);
    }

    public Dinero multiplicar(BigDecimal factor) {
        if (factor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El factor no puede ser negativo");
        }
        return new Dinero(this.monto.multiply(factor), this.moneda);
    }

    public boolean esMayorQue(Dinero otro) {
        validarMismaMoneda(otro);
        return this.monto.compareTo(otro.monto) > 0;
    }

    public boolean esMenorQue(Dinero otro) {
        validarMismaMoneda(otro);
        return this.monto.compareTo(otro.monto) < 0;
    }

    public boolean esMayorOIgualQue(Dinero otro) {
        validarMismaMoneda(otro);
        return this.monto.compareTo(otro.monto) >= 0;
    }

    public boolean esMenorOIgualQue(Dinero otro) {
        validarMismaMoneda(otro);
        return this.monto.compareTo(otro.monto) <= 0;
    }

    public boolean esCero() {
        return this.monto.compareTo(BigDecimal.ZERO) == 0;
    }

    private void validarMismaMoneda(Dinero otro) {
        if (!this.moneda.equals(otro.moneda)) {
            throw new IllegalArgumentException(
                "No se pueden operar montos de diferentes monedas: " + this.moneda + " y " + otro.moneda
            );
        }
    }

    public BigDecimal getMonto() {
        return monto;
    }

    /**
     * Alias de getMonto() para mayor claridad semántica
     * @return El valor del monto
     */
    public BigDecimal getValor() {
        return monto;
    }

    public String getMoneda() {
        return moneda;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dinero dinero = (Dinero) o;
        return monto.compareTo(dinero.monto) == 0 && Objects.equals(moneda, dinero.moneda);
    }

    @Override
    public int hashCode() {
        return Objects.hash(monto, moneda);
    }

    @Override
    public String toString() {
        return moneda + " " + monto.setScale(2, RoundingMode.HALF_UP);
    }
}
