package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Command para matrícula extemporánea
 *
 * ACTIVIDAD REAL: Matricularse fuera del plazo oficial (con penalidad)
 * Frecuencia: MEDIA (ocurre en cada periodo)
 * Actor: Estudiante
 *
 * Casos de uso:
 * - Estudiante perdió plazo de matrícula por viaje
 * - Problemas de salud durante matrícula
 * - Trámites administrativos retrasados
 * - Ingresante tardío (traslado, etc.)
 *
 * Reglas de negocio:
 * - Solo permitido dentro de ventana específica (ej: 2 semanas después)
 * - Requiere aprobación de coordinador
 * - Tiene penalidad/recargo económico
 * - Debe justificar el motivo
 * - Solo si hay cupo disponible en secciones
 */
public class MatriculaExtemporaneaCommand {

    private Long estudianteId;          // Estudiante que se matricula
    private List<Long> seccionesIds;    // Secciones a matricularse
    private String motivo;              // Justificación del retraso
    private String documentoSustento;   // URL documento que justifica
    private BigDecimal penalidad;       // Monto adicional por extemporánea
    private boolean requiereAprobacion; // Si requiere aprobación especial

    public MatriculaExtemporaneaCommand() {
        this.requiereAprobacion = true;
    }

    public MatriculaExtemporaneaCommand(Long estudianteId, List<Long> seccionesIds, String motivo) {
        this();
        this.estudianteId = estudianteId;
        this.seccionesIds = seccionesIds;
        this.motivo = motivo;
    }

    // Getters y Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public List<Long> getSeccionesIds() {
        return seccionesIds;
    }

    public void setSeccionesIds(List<Long> seccionesIds) {
        this.seccionesIds = seccionesIds;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getDocumentoSustento() {
        return documentoSustento;
    }

    public void setDocumentoSustento(String documentoSustento) {
        this.documentoSustento = documentoSustento;
    }

    public BigDecimal getPenalidad() {
        return penalidad;
    }

    public void setPenalidad(BigDecimal penalidad) {
        this.penalidad = penalidad;
    }

    public boolean isRequiereAprobacion() {
        return requiereAprobacion;
    }

    public void setRequiereAprobacion(boolean requiereAprobacion) {
        this.requiereAprobacion = requiereAprobacion;
    }
}

