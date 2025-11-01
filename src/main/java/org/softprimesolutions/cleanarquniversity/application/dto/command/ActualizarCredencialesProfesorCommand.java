package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para actualizar credenciales académicas del profesor
 *
 * ACTIVIDAD REAL: Actualizar especialidad y título académico del profesor
 * Frecuencia: BAJA (cuando obtiene nuevo grado o cambia de especialidad)
 * Actor: Recursos Humanos o Profesor
 *
 * Casos de uso:
 * - Profesor obtiene un nuevo grado académico (Maestría, Doctorado)
 * - Profesor se certifica en una nueva especialidad
 * - Actualización de información académica
 * - Cambio de área de especialización
 *
 * Reglas de negocio:
 * - Requiere documentación de sustento
 * - Cambios deben ser validados por Recursos Humanos
 * - Afecta la asignación de cursos que puede enseñar
 */
public class ActualizarCredencialesProfesorCommand {

    private Long profesorId;
    private String especialidad;
    private String tituloAcademico;
    private String documentoSustento; // URL del documento que sustenta el cambio

    public ActualizarCredencialesProfesorCommand() {
    }

    public ActualizarCredencialesProfesorCommand(Long profesorId, String especialidad, String tituloAcademico) {
        this.profesorId = profesorId;
        this.especialidad = especialidad;
        this.tituloAcademico = tituloAcademico;
    }

    // Getters y Setters
    public Long getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(Long profesorId) {
        this.profesorId = profesorId;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTituloAcademico() {
        return tituloAcademico;
    }

    public void setTituloAcademico(String tituloAcademico) {
        this.tituloAcademico = tituloAcademico;
    }

    public String getDocumentoSustento() {
        return documentoSustento;
    }

    public void setDocumentoSustento(String documentoSustento) {
        this.documentoSustento = documentoSustento;
    }
}

