package org.softprimesolutions.cleanarquniversity.domain.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad: Calificacion
 * Representa la calificación de un estudiante en un curso
 * Es parte del agregado Matricula (NO tiene identidad independiente fuera de Matricula)
 *
 * DDD: Las calificaciones son gestionadas por la Matrícula, formando parte del mismo
 * límite transaccional. No puede existir una calificación sin una matrícula.
 */
public class Calificacion extends BaseEntity<Long> {

    private BigDecimal nota;
    private String observacion;
    private LocalDateTime fechaRegistro;

    private static final BigDecimal NOTA_MINIMA = BigDecimal.ZERO;
    private static final BigDecimal NOTA_MAXIMA = new BigDecimal("20");
    private static final BigDecimal NOTA_APROBATORIA = new BigDecimal("10.5");

    private Calificacion() {
        this.fechaRegistro = LocalDateTime.now();
    }

    public static Calificacion crear() {
        return new Calificacion();
    }

    public void registrarNota(BigDecimal nota) {
        validarNota(nota);
        this.nota = nota.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    public void agregarObservacion(String observacion) {
        this.observacion = observacion;
    }

    public boolean tieneNota() {
        return this.nota != null;
    }

    public boolean estaAprobado() {
        if (this.nota == null) {
            return false;
        }
        return this.nota.compareTo(NOTA_APROBATORIA) >= 0;
    }

    public String getCalificacionCualitativa() {
        if (this.nota == null) {
            return "SIN CALIFICAR";
        }

        if (this.nota.compareTo(new BigDecimal("18")) >= 0) {
            return "EXCELENTE";
        } else if (this.nota.compareTo(new BigDecimal("15")) >= 0) {
            return "BUENO";
        } else if (this.nota.compareTo(NOTA_APROBATORIA) >= 0) {
            return "APROBADO";
        } else {
            return "DESAPROBADO";
        }
    }

    private void validarNota(BigDecimal nota) {
        if (nota == null) {
            throw new IllegalArgumentException("La nota es obligatoria");
        }

        if (nota.compareTo(NOTA_MINIMA) < 0) {
            throw new IllegalArgumentException("La nota no puede ser menor a " + NOTA_MINIMA);
        }

        if (nota.compareTo(NOTA_MAXIMA) > 0) {
            throw new IllegalArgumentException("La nota no puede ser mayor a " + NOTA_MAXIMA);
        }
    }

    // Getters
    public BigDecimal getNota() {
        return nota;
    }

    public String getObservacion() {
        return observacion;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public static BigDecimal getNotaMinima() {
        return NOTA_MINIMA;
    }

    public static BigDecimal getNotaMaxima() {
        return NOTA_MAXIMA;
    }

    public static BigDecimal getNotaAprobatoria() {
        return NOTA_APROBATORIA;
    }
}

