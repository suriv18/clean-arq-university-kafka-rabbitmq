package org.softprimesolutions.cleanarquniversity.shared.util;

/**
 * Utilidades de validación para tipos primitivos y validaciones básicas
 *
 * IMPORTANTE: Este utilitario NO reemplaza las validaciones de Value Objects.
 * Los Value Objects (Email, Telefono, DocumentoIdentidad, etc.) tienen sus
 * propias validaciones encapsuladas.
 *
 * Este utilitario es para:
 * - Validaciones de tipos primitivos (int, double, String básicos)
 * - Validaciones previas antes de crear Value Objects
 * - Validaciones en capas externas (DTOs, controllers)
 * - Precondiciones generales
 *
 * Úsalo cuando NO estés trabajando con Value Objects del dominio.
 */
public final class ValidationUtils {

    // Evitar instanciación
    private ValidationUtils() {
        throw new AssertionError("No se debe instanciar esta clase");
    }

    /**
     * Valida que una cadena no sea nula ni vacía
     * Úsala para validaciones de DTOs o parámetros primitivos
     */
    public static void requireNonEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " no puede estar vacío");
        }
    }

    /**
     * Valida que un valor entero esté dentro de un rango
     * Útil para validar edades, cantidades, etc.
     */
    public static void requireInRange(int value, int min, int max, String fieldName) {
        if (value < min || value > max) {
            throw new IllegalArgumentException(
                fieldName + " debe estar entre " + min + " y " + max
            );
        }
    }

    /**
     * Valida que un valor decimal sea positivo
     * Útil para validar montos, precios, etc.
     */
    public static void requirePositive(double value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " debe ser positivo");
        }
    }

    /**
     * Valida que un valor decimal no sea negativo
     * Útil para validar cantidades que pueden ser cero
     */
    public static void requireNonNegative(double value, String fieldName) {
        if (value < 0) {
            throw new IllegalArgumentException(fieldName + " no puede ser negativo");
        }
    }

    /**
     * Valida que un objeto no sea nulo
     * Precondición general para cualquier tipo
     */
    public static <T> void requireNonNull(T object, String fieldName) {
        if (object == null) {
            throw new IllegalArgumentException(fieldName + " no puede ser nulo");
        }
    }

    /**
     * Valida que una cadena tenga una longitud máxima
     * Útil para validar límites de campos en DTOs
     */
    public static void requireMaxLength(String value, int maxLength, String fieldName) {
        if (value != null && value.length() > maxLength) {
            throw new IllegalArgumentException(
                fieldName + " no puede exceder " + maxLength + " caracteres"
            );
        }
    }

    /**
     * Valida que una cadena tenga una longitud mínima
     */
    public static void requireMinLength(String value, int minLength, String fieldName) {
        if (value != null && value.length() < minLength) {
            throw new IllegalArgumentException(
                fieldName + " debe tener al menos " + minLength + " caracteres"
            );
        }
    }

    /**
     * Valida que una lista no esté vacía
     */
    public static <T> void requireNonEmptyList(java.util.List<T> list, String fieldName) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " no puede estar vacío");
        }
    }

    /**
     * Valida que un ID sea válido (mayor a 0)
     */
    public static void requireValidId(Long id, String entityName) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                "El ID de " + entityName + " debe ser un número positivo"
            );
        }
    }
}



