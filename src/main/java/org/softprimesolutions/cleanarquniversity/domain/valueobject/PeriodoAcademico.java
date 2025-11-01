package org.softprimesolutions.cleanarquniversity.domain.valueobject;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Value Object para Periodo Académico
 * Valida y encapsula el periodo académico (Ejemplo: 2025-1, 2025-2)
 */
public class PeriodoAcademico {

    private static final Pattern PERIODO_PATTERN = Pattern.compile("^\\d{4}-[1-2]$");

    private final String valor;
    private final int anio;
    private final int semestre;

    public PeriodoAcademico(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El periodo académico no puede ser nulo o vacío");
        }

        String trimmedValor = valor.trim();

        if (!PERIODO_PATTERN.matcher(trimmedValor).matches()) {
            throw new IllegalArgumentException(
                "El periodo académico debe tener el formato YYYY-N (donde N es 1 o 2): " + valor
            );
        }

        String[] partes = trimmedValor.split("-");
        this.anio = Integer.parseInt(partes[0]);
        this.semestre = Integer.parseInt(partes[1]);

        // Validar que el año sea razonable (entre 2000 y 2100)
        if (anio < 2000 || anio > 2100) {
            throw new IllegalArgumentException("El año debe estar entre 2000 y 2100: " + anio);
        }

        this.valor = trimmedValor;
    }

    public static PeriodoAcademico crear(int anio, int semestre) {
        if (semestre != 1 && semestre != 2) {
            throw new IllegalArgumentException("El semestre debe ser 1 o 2: " + semestre);
        }
        return new PeriodoAcademico(anio + "-" + semestre);
    }

    public PeriodoAcademico siguientePeriodo() {
        if (semestre == 1) {
            return new PeriodoAcademico(anio + "-2");
        } else {
            return new PeriodoAcademico((anio + 1) + "-1");
        }
    }

    public PeriodoAcademico periodoAnterior() {
        if (semestre == 2) {
            return new PeriodoAcademico(anio + "-1");
        } else {
            return new PeriodoAcademico((anio - 1) + "-2");
        }
    }

    public boolean esPosteriorA(PeriodoAcademico otro) {
        if (this.anio > otro.anio) return true;
        if (this.anio < otro.anio) return false;
        return this.semestre > otro.semestre;
    }

    public boolean esAnteriorA(PeriodoAcademico otro) {
        if (this.anio < otro.anio) return true;
        if (this.anio > otro.anio) return false;
        return this.semestre < otro.semestre;
    }

    public String getValor() {
        return valor;
    }

    public int getAnio() {
        return anio;
    }

    public int getSemestre() {
        return semestre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PeriodoAcademico that = (PeriodoAcademico) o;
        return Objects.equals(valor, that.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return valor;
    }
}

