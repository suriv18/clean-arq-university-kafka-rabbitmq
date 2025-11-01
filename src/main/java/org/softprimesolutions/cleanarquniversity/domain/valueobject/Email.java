package org.softprimesolutions.cleanarquniversity.domain.valueobject;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Value Object para Email
 * Valida que el email tenga un formato correcto
 */
public class Email {

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    private final String value;

    public Email(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("El email no puede ser nulo o vacío");
        }

        String trimmedValue = value.trim().toLowerCase();

        if (!EMAIL_PATTERN.matcher(trimmedValue).matches()) {
            throw new IllegalArgumentException("El formato del email no es válido: " + value);
        }

        if (trimmedValue.length() > 100) {
            throw new IllegalArgumentException("El email no puede tener más de 100 caracteres");
        }

        this.value = trimmedValue;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Email email = (Email) o;
        return Objects.equals(value, email.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}

