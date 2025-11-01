package org.softprimesolutions.cleanarquniversity.application.dto.command;

/**
 * DTO de comando para actualizar información de contacto de un estudiante
 */
public class ActualizarContactoEstudianteCommand {

    private Long estudianteId;
    private String email;
    private String telefono;
    private String direccion;

    public ActualizarContactoEstudianteCommand() {
    }

    public ActualizarContactoEstudianteCommand(Long estudianteId, String email, String telefono, String direccion) {
        this.estudianteId = estudianteId;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    // Getters y Setters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}

