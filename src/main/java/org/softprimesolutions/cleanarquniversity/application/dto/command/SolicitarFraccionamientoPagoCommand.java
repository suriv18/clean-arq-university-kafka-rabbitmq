package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Command para solicitar fraccionamiento de pago
 *
 * ACTIVIDAD REAL: Estudiante solicita pagar matrícula en cuotas
 * Frecuencia: ALTA (durante periodo de matrícula)
 * Actor: Estudiante
 *
 * Casos de uso:
 * - Estudiante no puede pagar el monto completo
 * - Solicita dividir en 2, 3 o 4 cuotas
 * - Requiere análisis socioeconómico
 * - Puede tener recargo por fraccionamiento
 *
 * Reglas de negocio:
 * - Requiere aprobación de tesorería
 * - Máximo 4 cuotas según reglamento
 * - Primera cuota al momento de matrícula
 * - Puede tener interés/recargo
 * - No puede estar en deuda de periodos anteriores
 */
public class SolicitarFraccionamientoPagoCommand {

    private Long matriculaId;           // Matrícula a fraccionar
    private Integer numeroCuotas;       // Número de cuotas (2, 3 o 4)
    private List<DetalleCuota> cuotas;  // Detalle de cada cuota
    private String justificacion;       // Motivo de la solicitud
    private String documentoSustento;   // URL documento socioeconómico

    public SolicitarFraccionamientoPagoCommand() {
    }

    public SolicitarFraccionamientoPagoCommand(Long matriculaId, Integer numeroCuotas, String justificacion) {
        this.matriculaId = matriculaId;
        this.numeroCuotas = numeroCuotas;
        this.justificacion = justificacion;
    }

    /**
     * Detalle de cada cuota del fraccionamiento
     */
    public static class DetalleCuota {
        private Integer numeroCuota;      // 1, 2, 3, 4
        private BigDecimal monto;         // Monto de la cuota
        private LocalDate fechaVencimiento; // Fecha límite de pago
        private BigDecimal recargo;       // Recargo por fraccionamiento (si aplica)

        public DetalleCuota() {
        }

        public DetalleCuota(Integer numeroCuota, BigDecimal monto, LocalDate fechaVencimiento) {
            this.numeroCuota = numeroCuota;
            this.monto = monto;
            this.fechaVencimiento = fechaVencimiento;
            this.recargo = BigDecimal.ZERO;
        }

        // Getters y Setters
        public Integer getNumeroCuota() {
            return numeroCuota;
        }

        public void setNumeroCuota(Integer numeroCuota) {
            this.numeroCuota = numeroCuota;
        }

        public BigDecimal getMonto() {
            return monto;
        }

        public void setMonto(BigDecimal monto) {
            this.monto = monto;
        }

        public LocalDate getFechaVencimiento() {
            return fechaVencimiento;
        }

        public void setFechaVencimiento(LocalDate fechaVencimiento) {
            this.fechaVencimiento = fechaVencimiento;
        }

        public BigDecimal getRecargo() {
            return recargo;
        }

        public void setRecargo(BigDecimal recargo) {
            this.recargo = recargo;
        }
    }

    // Getters y Setters
    public Long getMatriculaId() {
        return matriculaId;
    }

    public void setMatriculaId(Long matriculaId) {
        this.matriculaId = matriculaId;
    }

    public Integer getNumeroCuotas() {
        return numeroCuotas;
    }

    public void setNumeroCuotas(Integer numeroCuotas) {
        this.numeroCuotas = numeroCuotas;
    }

    public List<DetalleCuota> getCuotas() {
        return cuotas;
    }

    public void setCuotas(List<DetalleCuota> cuotas) {
        this.cuotas = cuotas;
    }

    public String getJustificacion() {
        return justificacion;
    }

    public void setJustificacion(String justificacion) {
        this.justificacion = justificacion;
    }

    public String getDocumentoSustento() {
        return documentoSustento;
    }

    public void setDocumentoSustento(String documentoSustento) {
        this.documentoSustento = documentoSustento;
    }
}

