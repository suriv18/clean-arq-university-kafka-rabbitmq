package org.softprimesolutions.cleanarquniversity.application.dto.command;

import java.time.LocalDate;

/**
 * DTO de comando para crear un Profesor
 */
public class CrearProfesorCommand {

    private String nombre;
    private String apellido;
    private String tipoDocumento;  // DNI, CARNET_EXTRANJERIA, PASAPORTE
    private String numeroDocumento;
    private String email;
    private String telefono;
    private String especialidad;
    private String tituloAcademico;  // Licenciado, Magister, Doctor, etc.
    private String gradoAcademico;   // Bachiller, Maestría, Doctorado
    private LocalDate fechaNacimiento;

    public CrearProfesorCommand() {
    }

    public CrearProfesorCommand(String nombre, String apellido, String tipoDocumento,
                                String numeroDocumento, String email, String especialidad,
                                String tituloAcademico) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.email = email;
        this.especialidad = especialidad;
        this.tituloAcademico = tituloAcademico;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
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

    public String getGradoAcademico() {
        return gradoAcademico;
    }

    public void setGradoAcademico(String gradoAcademico) {
        this.gradoAcademico = gradoAcademico;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
}

