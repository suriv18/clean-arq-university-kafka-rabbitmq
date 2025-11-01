package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para solicitar ampliación de cupo en una sección
 *
 * ACTIVIDAD REAL: Estudiante solicita entrar a una sección que está llena
 * Frecuencia: ALTA (durante periodo de matrícula)
 *
 * Casos de uso:
 * - Sección llena pero estudiante necesita ese horario
 * - Única sección disponible del curso prerequisito
 * - Estudiante de último ciclo que necesita el curso para graduarse
 *
 * Reglas de negocio:
 * - Requiere aprobación del coordinador o director de carrera
 * - Solo permitido si hay capacidad física en el aula
 * - Puede requerir justificación (ej: curso para graduarse)
 * - Tiene fecha límite para solicitar
 */
public class SolicitarAmpliacionCupoCommand {

    private Long estudianteId;     // Estudiante que solicita
    private Long seccionId;        // Sección a la que quiere entrar
    private String justificacion;  // Motivo de la solicitud
    private boolean esUrgente;     // Si es urgente (ej: último ciclo)
    private String documentoSustento; // URL del documento de sustento (opcional)

    public SolicitarAmpliacionCupoCommand() {
    }

    public SolicitarAmpliacionCupoCommand(Long estudianteId, Long seccionId, String justificacion) {
        this.estudianteId = estudianteId;
        this.seccionId = seccionId;
        this.justificacion = justificacion;
        this.esUrgente = false;
    }

    // Getters y Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public Long getSeccionId() {
        return seccionId;
    }

    public void setSeccionId(Long seccionId) {
        this.seccionId = seccionId;
    }

    public String getJustificacion() {
        return justificacion;
    }

    public void setJustificacion(String justificacion) {
        this.justificacion = justificacion;
    }

    public boolean isEsUrgente() {
        return esUrgente;
    }

    public void setEsUrgente(boolean esUrgente) {
        this.esUrgente = esUrgente;
    }

    public String getDocumentoSustento() {
        return documentoSustento;
    }

    public void setDocumentoSustento(String documentoSustento) {
        this.documentoSustento = documentoSustento;
    }
}

