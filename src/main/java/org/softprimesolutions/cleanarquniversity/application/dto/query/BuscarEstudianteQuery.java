package org.softprimesolutions.cleanarquniversity.application.dto.query;

/**
 * DTO de consulta para filtrar estudiantes
 * Usado en queries de solo lectura (CQRS)
 */
public class BuscarEstudianteQuery {

    private String apellido;
    private String numeroDocumento;
    private String email;
    private Boolean soloActivos;

    public BuscarEstudianteQuery() {
    }

    // Getters y Setters
    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getSoloActivos() {
        return soloActivos;
    }

    public void setSoloActivos(Boolean soloActivos) {
        this.soloActivos = soloActivos;
    }
}

