package org.softprimesolutions.cleanarquniversity.application.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO de respuesta para Matrícula
 * Incluye pagos y calificación como DTOs anidados
 */
public class MatriculaResponse {

    private Long id;
    private Long estudianteId;
    private String nombreEstudiante;  // Denormalizado
    private Long seccionId;
    private String codigoSeccion;  // Denormalizado
    private String nombreCurso;    // Denormalizado
    private LocalDate fechaMatricula;
    private String estado;  // PENDIENTE, PAGADO, ANULADO, COMPLETADO
    private BigDecimal costo;
    private String moneda;
    private BigDecimal totalPagado;
    private BigDecimal saldoPendiente;
    private LocalDateTime fechaRegistro;
    private List<PagoDTO> pagos;
    private CalificacionDTO calificacion;

    public MatriculaResponse() {
        this.pagos = new ArrayList<>();
    }

    /**
     * DTO anidado para Pago
     */
    public static class PagoDTO {
        private Long id;
        private LocalDate fechaPago;
        private BigDecimal monto;
        private String moneda;
        private String metodoPago;
        private String referencia;
        private String estado;  // PENDIENTE, PROCESADO, RECHAZADO
        private LocalDateTime fechaRegistro;

        public PagoDTO() {
        }

        // Getters y Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public LocalDate getFechaPago() {
            return fechaPago;
        }

        public void setFechaPago(LocalDate fechaPago) {
            this.fechaPago = fechaPago;
        }

        public BigDecimal getMonto() {
            return monto;
        }

        public void setMonto(BigDecimal monto) {
            this.monto = monto;
        }

        public String getMoneda() {
            return moneda;
        }

        public void setMoneda(String moneda) {
            this.moneda = moneda;
        }

        public String getMetodoPago() {
            return metodoPago;
        }

        public void setMetodoPago(String metodoPago) {
            this.metodoPago = metodoPago;
        }

        public String getReferencia() {
            return referencia;
        }

        public void setReferencia(String referencia) {
            this.referencia = referencia;
        }

        public String getEstado() {
            return estado;
        }

        public void setEstado(String estado) {
            this.estado = estado;
        }

        public LocalDateTime getFechaRegistro() {
            return fechaRegistro;
        }

        public void setFechaRegistro(LocalDateTime fechaRegistro) {
            this.fechaRegistro = fechaRegistro;
        }
    }

    /**
     * DTO anidado para Calificación
     */
    public static class CalificacionDTO {
        private Long id;
        private BigDecimal nota;
        private String calificacionCualitativa;  // EXCELENTE, BUENO, APROBADO, DESAPROBADO
        private boolean aprobado;
        private String observacion;
        private LocalDateTime fechaRegistro;

        public CalificacionDTO() {
        }

        // Getters y Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public BigDecimal getNota() {
            return nota;
        }

        public void setNota(BigDecimal nota) {
            this.nota = nota;
        }

        public String getCalificacionCualitativa() {
            return calificacionCualitativa;
        }

        public void setCalificacionCualitativa(String calificacionCualitativa) {
            this.calificacionCualitativa = calificacionCualitativa;
        }

        public boolean isAprobado() {
            return aprobado;
        }

        public void setAprobado(boolean aprobado) {
            this.aprobado = aprobado;
        }

        public String getObservacion() {
            return observacion;
        }

        public void setObservacion(String observacion) {
            this.observacion = observacion;
        }

        public LocalDateTime getFechaRegistro() {
            return fechaRegistro;
        }

        public void setFechaRegistro(LocalDateTime fechaRegistro) {
            this.fechaRegistro = fechaRegistro;
        }
    }

    // Getters y Setters de MatriculaResponse
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public Long getSeccionId() {
        return seccionId;
    }

    public void setSeccionId(Long seccionId) {
        this.seccionId = seccionId;
    }

    public String getCodigoSeccion() {
        return codigoSeccion;
    }

    public void setCodigoSeccion(String codigoSeccion) {
        this.codigoSeccion = codigoSeccion;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public LocalDate getFechaMatricula() {
        return fechaMatricula;
    }

    public void setFechaMatricula(LocalDate fechaMatricula) {
        this.fechaMatricula = fechaMatricula;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public BigDecimal getTotalPagado() {
        return totalPagado;
    }

    public void setTotalPagado(BigDecimal totalPagado) {
        this.totalPagado = totalPagado;
    }

    public BigDecimal getSaldoPendiente() {
        return saldoPendiente;
    }

    public void setSaldoPendiente(BigDecimal saldoPendiente) {
        this.saldoPendiente = saldoPendiente;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public List<PagoDTO> getPagos() {
        return pagos;
    }

    public void setPagos(List<PagoDTO> pagos) {
        this.pagos = pagos;
    }

    public CalificacionDTO getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(CalificacionDTO calificacion) {
        this.calificacion = calificacion;
    }
}

