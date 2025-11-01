package org.softprimesolutions.cleanarquniversity.shared.specification;

/**
 * Patrón Specification
 *
 * Permite encapsular reglas de negocio complejas en objetos reutilizables
 * que pueden ser combinados usando operadores lógicos.
 *
 * Ejemplo de uso:
 * <pre>
 * Specification<Estudiante> esActivo = estudiante -> estudiante.isActivo();
 * Specification<Estudiante> esMayorDeEdad = estudiante -> estudiante.calcularEdad() >= 18;
 *
 * Specification<Estudiante> criterio = esActivo.and(esMayorDeEdad);
 * boolean cumple = criterio.isSatisfiedBy(estudiante);
 * </pre>
 *
 * @param <T> Tipo de entidad sobre la que se aplica la especificación
 */
@FunctionalInterface
public interface Specification<T> {

    /**
     * Verifica si el objeto candidato satisface esta especificación
     *
     * @param candidate Objeto a evaluar
     * @return true si satisface la especificación, false en caso contrario
     */
    boolean isSatisfiedBy(T candidate);

    /**
     * Combina esta especificación con otra usando operador AND lógico
     *
     * @param other Otra especificación
     * @return Nueva especificación que es true solo si ambas son true
     */
    default Specification<T> and(Specification<T> other) {
        return candidate -> this.isSatisfiedBy(candidate) && other.isSatisfiedBy(candidate);
    }

    /**
     * Combina esta especificación con otra usando operador OR lógico
     *
     * @param other Otra especificación
     * @return Nueva especificación que es true si alguna es true
     */
    default Specification<T> or(Specification<T> other) {
        return candidate -> this.isSatisfiedBy(candidate) || other.isSatisfiedBy(candidate);
    }

    /**
     * Niega esta especificación
     *
     * @return Nueva especificación que invierte el resultado
     */
    default Specification<T> not() {
        return candidate -> !this.isSatisfiedBy(candidate);
    }
}

