package org.softprimesolutions.cleanarquniversity.domain.valueobject;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Value Object para Teléfono
 * Valida números de teléfono peruanos (móvil y fijo)
 */
public class Telefono {

    private static final Pattern MOVIL_PATTERN = Pattern.compile("^9\\d{8}$");
    private static final Pattern FIJO_PATTERN = Pattern.compile("^\\d{7}$");
    private static final Pattern INTERNACIONAL_PATTERN = Pattern.compile("^\\+\\d{10,15}$");

    private final String numero;

    public Telefono(String numero) {
        if (numero == null || numero.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de teléfono no puede ser nulo o vacío");
        }

        String trimmedNumero = numero.trim();

        validarFormato(trimmedNumero);

        this.numero = trimmedNumero;
    }

    private void validarFormato(String numero) {
        // Validar teléfono móvil peruano (9 dígitos, empieza con 9)
        if (MOVIL_PATTERN.matcher(numero).matches()) {
            return;
        }

        // Validar teléfono fijo peruano (7 dígitos)
        if (FIJO_PATTERN.matcher(numero).matches()) {
            return;
        }

        // Validar teléfono internacional (con código de país)
        if (INTERNACIONAL_PATTERN.matcher(numero).matches()) {
            return;
        }

        throw new IllegalArgumentException(
            "El teléfono debe ser un número móvil (9 dígitos comenzando con 9), " +
            "fijo (7 dígitos) o internacional (con + y código de país): " + numero
        );
    }

    public String getNumero() {
        return numero;
    }

    public boolean esMovil() {
        return MOVIL_PATTERN.matcher(numero).matches();
    }

    public boolean esFijo() {
        return FIJO_PATTERN.matcher(numero).matches();
    }

    public boolean esInternacional() {
        return INTERNACIONAL_PATTERN.matcher(numero).matches();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Telefono telefono = (Telefono) o;
        return Objects.equals(numero, telefono.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }

    @Override
    public String toString() {
        return numero;
    }
}

