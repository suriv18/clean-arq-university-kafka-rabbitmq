package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para generar certificado de estudios
 *
 * ACTIVIDAD REAL: Estudiante solicita certificado oficial de sus estudios
 * Frecuencia: ALTA (diaria/semanal)
 *
 * Casos de uso:
 * - Certificado para postular a trabajo
 * - Certificado para trámites de beca
 * - Certificado para trámite de visa
 * - Certificado para convalidación en otra universidad
 *
 * Reglas de negocio:
 * - Estudiante debe estar al día en pagos
 * - Puede ser parcial (solo algunos ciclos) o completo
 * - Tiene costo según arancel
 * - Se genera en formato PDF con firma digital
 * - Incluye código de verificación
 */
public class GenerarCertificadoEstudiosCommand {

    private Long estudianteId;         // Estudiante que solicita
    private TipoCertificado tipo;      // Tipo de certificado
    private boolean incluirNotas;      // Si incluye calificaciones
    private String proposito;          // Propósito del certificado
    private boolean urgente;           // Entrega urgente (tiene costo adicional)
    private Integer cantidadCopias;    // Número de copias solicitadas

    public enum TipoCertificado {
        COMPLETO("Certificado de Estudios Completo"),
        PARCIAL("Certificado de Estudios Parcial"),
        EGRESADO("Certificado de Egresado"),
        RANKING("Certificado de Ranking Académico");

        private final String descripcion;

        TipoCertificado(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public GenerarCertificadoEstudiosCommand() {
        this.tipo = TipoCertificado.COMPLETO;
        this.incluirNotas = true;
        this.urgente = false;
        this.cantidadCopias = 1;
    }

    public GenerarCertificadoEstudiosCommand(Long estudianteId, TipoCertificado tipo) {
        this();
        this.estudianteId = estudianteId;
        this.tipo = tipo;
    }

    // Getters y Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public TipoCertificado getTipo() {
        return tipo;
    }

    public void setTipo(TipoCertificado tipo) {
        this.tipo = tipo;
    }

    public boolean isIncluirNotas() {
        return incluirNotas;
    }

    public void setIncluirNotas(boolean incluirNotas) {
        this.incluirNotas = incluirNotas;
    }

    public String getProposito() {
        return proposito;
    }

    public void setProposito(String proposito) {
        this.proposito = proposito;
    }

    public boolean isUrgente() {
        return urgente;
    }

    public void setUrgente(boolean urgente) {
        this.urgente = urgente;
    }

    public Integer getCantidadCopias() {
        return cantidadCopias;
    }

    public void setCantidadCopias(Integer cantidadCopias) {
        this.cantidadCopias = cantidadCopias;
    }
}

