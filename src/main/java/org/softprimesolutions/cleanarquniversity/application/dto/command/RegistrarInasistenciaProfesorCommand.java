package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.time.LocalDate;

/**
 * Command para registrar inasistencia del profesor
 *
 * ACTIVIDAD REAL: Profesor no asistió a clase (con o sin aviso)
 * Frecuencia: BAJA (ocasional)
 * Actor: Coordinador Académico o Sistema Automático
 *
 * Casos de uso:
 * - Profesor faltó sin previo aviso (emergencia)
 * - Profesor avisó pero no se encontró reemplazo
 * - Registro para control de asistencia docente
 * - Genera plan de recuperación de clases
 *
 * Reglas de negocio:
 * - Afecta evaluación docente
 * - Requiere justificación si supera límite
 * - Debe programarse recuperación de clase
 * - Notifica a estudiantes de la sección
 * - Se registra en expediente del profesor
 */
public class RegistrarInasistenciaProfesorCommand {

    private Long profesorId;
    private Long seccionId;               // Sección donde faltó
    private LocalDate fecha;              // Fecha de la inasistencia
    private boolean justificada;          // Si tiene justificación
    private String motivo;                // Motivo de la inasistencia
    private String documentoSustento;     // URL del sustento (cert. médico, etc.)
    private boolean programarRecuperacion; // Si se debe programar recuperación

    public RegistrarInasistenciaProfesorCommand() {
        this.fecha = LocalDate.now();
        this.justificada = false;
        this.programarRecuperacion = true;
    }

    public RegistrarInasistenciaProfesorCommand(Long profesorId, Long seccionId, LocalDate fecha) {
        this();
        this.profesorId = profesorId;
        this.seccionId = seccionId;
        this.fecha = fecha;
    }

    // Getters y Setters
    public Long getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(Long profesorId) {
        this.profesorId = profesorId;
    }

    public Long getSeccionId() {
        return seccionId;
    }

    public void setSeccionId(Long seccionId) {
        this.seccionId = seccionId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public boolean isJustificada() {
        return justificada;
    }

    public void setJustificada(boolean justificada) {
        this.justificada = justificada;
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

    public boolean isProgramarRecuperacion() {
        return programarRecuperacion;
    }

    public void setProgramarRecuperacion(boolean programarRecuperacion) {
        this.programarRecuperacion = programarRecuperacion;
    }
}

