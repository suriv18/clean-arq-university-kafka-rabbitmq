package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.math.BigDecimal;

/**
 * Command para aplicar descuento o beca a matrícula
 *
 * ACTIVIDAD REAL: Aplicar descuento por mérito académico, necesidad económica, etc.
 * Frecuencia: ALTA (durante proceso de matrícula)
 * Actor: Coordinador Académico o Tesorería
 *
 * Casos de uso:
 * - Beca por excelencia académica (tercio superior)
 * - Descuento por hermanos estudiando
 * - Beca deportiva o cultural
 * - Descuento por convenio institucional
 * - Beca por situación socioeconómica
 *
 * Reglas de negocio:
 * - Requiere documentación sustentoria
 * - Solo autorizado por personal autorizado
 * - Puede combinarse varios descuentos con límite máximo
 * - Se registra en expediente del estudiante
 * - Afecta cálculo del monto a pagar
 */
public class AplicarDescuentoCommand {

    private Long matriculaId;           // Matrícula a la que se aplica
    private TipoDescuento tipo;         // Tipo de descuento/beca
    private TipoValor tipoValor;        // PORCENTAJE o MONTO_FIJO
    private BigDecimal valor;           // Valor del descuento (% o monto)
    private String justificacion;       // Justificación del descuento
    private String documentoSustento;   // URL documento que sustenta
    private Long autorizadoPorId;       // ID de quien autoriza

    public enum TipoDescuento {
        BECA_EXCELENCIA("Beca por Excelencia Académica"),
        BECA_DEPORTIVA("Beca Deportiva"),
        BECA_CULTURAL("Beca Cultural"),
        BECA_SOCIOECONOMICA("Beca Socioeconómica"),
        DESCUENTO_HERMANOS("Descuento por Hermanos"),
        DESCUENTO_CONVENIO("Descuento por Convenio Institucional"),
        DESCUENTO_PRONTO_PAGO("Descuento por Pronto Pago"),
        DESCUENTO_EGRESADO("Descuento para Hijos de Egresados"),
        OTRO("Otro Descuento");

        private final String descripcion;

        TipoDescuento(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public enum TipoValor {
        PORCENTAJE,    // Ej: 20% de descuento
        MONTO_FIJO     // Ej: S/ 500 de descuento
    }

    public AplicarDescuentoCommand() {
        this.tipoValor = TipoValor.PORCENTAJE;
    }

    public AplicarDescuentoCommand(Long matriculaId, TipoDescuento tipo, BigDecimal valor) {
        this();
        this.matriculaId = matriculaId;
        this.tipo = tipo;
        this.valor = valor;
    }

    // Getters y Setters
    public Long getMatriculaId() {
        return matriculaId;
    }

    public void setMatriculaId(Long matriculaId) {
        this.matriculaId = matriculaId;
    }

    public TipoDescuento getTipo() {
        return tipo;
    }

    public void setTipo(TipoDescuento tipo) {
        this.tipo = tipo;
    }

    public TipoValor getTipoValor() {
        return tipoValor;
    }

    public void setTipoValor(TipoValor tipoValor) {
        this.tipoValor = tipoValor;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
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

    public Long getAutorizadoPorId() {
        return autorizadoPorId;
    }

    public void setAutorizadoPorId(Long autorizadoPorId) {
        this.autorizadoPorId = autorizadoPorId;
    }
}

