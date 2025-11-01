package org.softprimesolutions.cleanarquniversity.shared.constant;

/**
 * Constantes del dominio compartidas entre todos los bounded contexts
 *
 * Estas constantes representan valores del negocio que son invariables
 * y utilizados en múltiples capas de la aplicación.
 */
public final class DomainConstants {

    // Evitar instanciación
    private DomainConstants() {
        throw new AssertionError("No se debe instanciar esta clase");
    }

    /**
     * Constantes de validación para estudiantes
     */
    public static final class Estudiante {
        public static final int EDAD_MINIMA = 16;
        public static final int EDAD_MAXIMA = 65;
        public static final int MAX_LONGITUD_NOMBRE = 50;
        public static final int MAX_LONGITUD_APELLIDO = 50;
        public static final int MAX_LONGITUD_DIRECCION = 255;

        private Estudiante() {}
    }

    /**
     * Constantes de créditos académicos
     */
    public static final class Creditos {
        public static final int CREDITOS_MINIMOS_POR_CURSO = 1;
        public static final int CREDITOS_MAXIMOS_POR_CURSO = 10;
        public static final int CREDITOS_MINIMOS_POR_PERIODO = 12;
        public static final int CREDITOS_MAXIMOS_POR_PERIODO = 24;

        private Creditos() {}
    }

    /**
     * Constantes de capacidad de secciones
     */
    public static final class Seccion {
        public static final int CAPACIDAD_MINIMA = 5;
        public static final int CAPACIDAD_MAXIMA = 100;
        public static final int CAPACIDAD_DEFAULT = 30;

        private Seccion() {}
    }

    /**
     * Constantes de calificaciones
     */
    public static final class Calificacion {
        public static final double NOTA_MINIMA = 0.0;
        public static final double NOTA_MAXIMA = 20.0;
        public static final double NOTA_APROBATORIA = 10.5;

        private Calificacion() {}
    }

    /**
     * Constantes de períodos académicos
     */
    public static final class Periodo {
        public static final int SEMANAS_POR_PERIODO = 16;
        public static final int PERIODOS_POR_ANIO = 2;

        private Periodo() {}
    }

    /**
     * Constantes de carrera
     */
    public static final class Carrera {
        public static final int DURACION_MINIMA_SEMESTRES = 2;
        public static final int DURACION_MAXIMA_SEMESTRES = 12;
        public static final int MAX_LONGITUD_CODIGO = 20;
        public static final int MAX_LONGITUD_NOMBRE = 100;

        private Carrera() {}
    }

    /**
     * Constantes de moneda
     */
    public static final class Moneda {
        public static final String MONEDA_DEFAULT = "PEN";
        public static final String SIMBOLO_DEFAULT = "S/";

        private Moneda() {}
    }
}

