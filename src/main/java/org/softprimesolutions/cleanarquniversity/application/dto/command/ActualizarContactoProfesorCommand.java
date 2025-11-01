package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * Command para actualizar contacto de profesor
 *
 * ACTIVIDAD REAL: Profesor actualiza su información de contacto
 * Frecuencia: MEDIA (cuando cambia teléfono, email, etc.)
 * Actor: Profesor o Recursos Humanos
 *
 * Casos de uso:
 * - Profesor cambia de número celular
 * - Profesor actualiza email personal
 * - Cambio de dirección domiciliaria
 * - Actualización de datos para planilla
 *
 * Reglas de negocio:
 * - El profesor puede actualizar sus propios datos
 * - Cambios críticos requieren documentación
 * - Email debe ser único en el sistema
 * - Se notifica a RRHH de cambios importantes
 */
public class ActualizarContactoProfesorCommand {

    private Long profesorId;
    private String nuevoEmail;        // Nuevo email (opcional)
    private String nuevoTelefono;     // Nuevo teléfono (opcional)
    private String nuevaDireccion;    // Nueva dirección (opcional)
    private String documentoSustento; // URL documento que sustenta el cambio

    public ActualizarContactoProfesorCommand() {
    }

    public ActualizarContactoProfesorCommand(Long profesorId) {
        this.profesorId = profesorId;
    }

    // Getters y Setters
    public Long getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(Long profesorId) {
        this.profesorId = profesorId;
    }

    public String getNuevoEmail() {
        return nuevoEmail;
    }

    public void setNuevoEmail(String nuevoEmail) {
        this.nuevoEmail = nuevoEmail;
    }

    public String getNuevoTelefono() {
        return nuevoTelefono;
    }

    public void setNuevoTelefono(String nuevoTelefono) {
        this.nuevoTelefono = nuevoTelefono;
    }

    public String getNuevaDireccion() {
        return nuevaDireccion;
    }

    public void setNuevaDireccion(String nuevaDireccion) {
        this.nuevaDireccion = nuevaDireccion;
    }

    public String getDocumentoSustento() {
        return documentoSustento;
    }

    public void setDocumentoSustento(String documentoSustento) {
        this.documentoSustento = documentoSustento;
    }
}

