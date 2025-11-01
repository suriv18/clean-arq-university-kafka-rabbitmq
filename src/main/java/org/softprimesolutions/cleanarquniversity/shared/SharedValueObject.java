package org.softprimesolutions.cleanarquniversity.shared;

/**
 * Interfaz marcadora para Value Objects del Shared Kernel
 *
 * Un Value Object es un objeto inmutable que se define por sus atributos
 * y no por su identidad. Dos value objects con los mismos valores son iguales.
 *
 * Características de un Value Object:
 * - Inmutable
 * - Sin identidad propia
 * - Se compara por valor, no por referencia
 * - Debe implementar equals() y hashCode()
 *
 * Ejemplos: Email, Dinero, DocumentoIdentidad, PeriodoAcademico
 */
public interface SharedValueObject {
    // Interfaz marcadora - no requiere métodos
}

