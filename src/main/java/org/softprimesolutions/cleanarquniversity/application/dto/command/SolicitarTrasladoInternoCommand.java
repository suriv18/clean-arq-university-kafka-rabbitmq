package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para solicitar traslado interno (cambio de carrera)
 *
 * ACTIVIDAD REAL: Estudiante solicita cambiar de carrera dentro de la universidad
 * Frecuencia: BAJA (por periodo académico)
 * Actor: Estudiante
 *
 * Casos de uso:
 * - Estudiante descubre que eligió carrera equivocada
 * - Vocación encontrada en otra área
 * - Mejores oportunidades laborales en otra carrera
 * - Recomendación familiar/profesional
 *
 * Reglas de negocio:
 * - Requiere aprobación de ambas carreras
 * - Mínimo de créditos aprobados requerido
 * - Análisis de convalidaciones necesario
 * - Solo permitido cierto número de veces
 * - Afecta matrículas actuales
 */
public class SolicitarTrasladoInternoCommand {

    private Long estudianteId;          // Estudiante que solicita
    private Long carreraActualId;       // Carrera actual
    private Long carreraNuevaId;        // Carrera a la que desea trasladarse
    private String motivo;              // Justificación del traslado
    private String documentoSustento;   // URL documentos de sustento
    private boolean solicitarConvalidacion; // Si solicita análisis de convalidaciones

    public SolicitarTrasladoInternoCommand() {
        this.solicitarConvalidacion = true;
    }

    public SolicitarTrasladoInternoCommand(Long estudianteId, Long carreraActualId,
                                          Long carreraNuevaId, String motivo) {
        this();
        this.estudianteId = estudianteId;
        this.carreraActualId = carreraActualId;
        this.carreraNuevaId = carreraNuevaId;
        this.motivo = motivo;
    }

    // Getters y Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public Long getCarreraActualId() {
        return carreraActualId;
    }

    public void setCarreraActualId(Long carreraActualId) {
        this.carreraActualId = carreraActualId;
    }

    public Long getCarreraNuevaId() {
        return carreraNuevaId;
    }

    public void setCarreraNuevaId(Long carreraNuevaId) {
        this.carreraNuevaId = carreraNuevaId;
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

    public boolean isSolicitarConvalidacion() {
        return solicitarConvalidacion;
    }

    public void setSolicitarConvalidacion(boolean solicitarConvalidacion) {
        this.solicitarConvalidacion = solicitarConvalidacion;
    }
}

