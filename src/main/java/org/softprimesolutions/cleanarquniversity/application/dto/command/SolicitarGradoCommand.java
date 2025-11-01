package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para solicitar grado académico o título profesional
 *
 * ACTIVIDAD REAL: Estudiante egresado solicita tramitar su grado/título
 * Frecuencia: BAJA (anual)
 * Actor: Egresado
 *
 * Casos de uso:
 * - Solicitar bachiller (pregrado)
 * - Solicitar título profesional
 * - Solicitar título de segunda especialidad
 * - Solicitar maestría
 * - Solicitar doctorado
 *
 * Reglas de negocio:
 * - Debe haber completado todos los cursos
 * - Promedio mínimo requerido
 * - No tener deudas pendientes
 * - Presentar documentos requeridos
 * - Pago de derechos de grado
 */
public class SolicitarGradoCommand {

    private Long estudianteId;
    private TipoGrado tipoGrado;
    private String tituloTesis;           // Título de tesis (si aplica)
    private ModalidadGrado modalidad;
    private String documentoSustento;     // URL documentos requeridos

    public enum TipoGrado {
        BACHILLER("Grado de Bachiller"),
        TITULO_PROFESIONAL("Título Profesional"),
        SEGUNDA_ESPECIALIDAD("Título de Segunda Especialidad"),
        MAESTRIA("Grado de Maestro"),
        DOCTORADO("Grado de Doctor");

        private final String descripcion;

        TipoGrado(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public enum ModalidadGrado {
        TESIS("Tesis"),
        TRABAJO_SUFICIENCIA("Trabajo de Suficiencia Profesional"),
        EXAMEN_SUFICIENCIA("Examen de Suficiencia"),
        CURSO_ACTUALIZACION("Curso de Actualización");

        private final String descripcion;

        ModalidadGrado(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public SolicitarGradoCommand() {
    }

    public SolicitarGradoCommand(Long estudianteId, TipoGrado tipoGrado, ModalidadGrado modalidad) {
        this.estudianteId = estudianteId;
        this.tipoGrado = tipoGrado;
        this.modalidad = modalidad;
    }

    // Getters y Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public TipoGrado getTipoGrado() {
        return tipoGrado;
    }

    public void setTipoGrado(TipoGrado tipoGrado) {
        this.tipoGrado = tipoGrado;
    }

    public String getTituloTesis() {
        return tituloTesis;
    }

    public void setTituloTesis(String tituloTesis) {
        this.tituloTesis = tituloTesis;
    }

    public ModalidadGrado getModalidad() {
        return modalidad;
    }

    public void setModalidad(ModalidadGrado modalidad) {
        this.modalidad = modalidad;
    }

    public String getDocumentoSustento() {
        return documentoSustento;
    }

    public void setDocumentoSustento(String documentoSustento) {
        this.documentoSustento = documentoSustento;
    }
}

