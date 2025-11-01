package org.softprimesolutions.cleanarquniversity.domain.entity;

import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Telefono;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

/**
 * Aggregate Root: Estudiante
 * Representa a un estudiante en el sistema universitario
 */
public class Estudiante extends BaseEntity<Long> implements AggregateRoot {

    private String nombre;
    private String apellido;
    private DocumentoIdentidad documentoIdentidad;
    private Email email;
    private Telefono telefono;
    private LocalDate fechaNacimiento;
    private String direccion;
    private LocalDateTime fechaRegistro;
    private boolean activo;

    // Constructor para creación
    private Estudiante() {
        this.fechaRegistro = LocalDateTime.now();
        this.activo = true;
    }

    // Factory method para crear un nuevo estudiante
    public static Estudiante crear(
            String nombre,
            String apellido,
            DocumentoIdentidad documentoIdentidad,
            Email email,
            LocalDate fechaNacimiento) {

        Estudiante estudiante = new Estudiante();
        estudiante.validarNombre(nombre);
        estudiante.validarApellido(apellido);
        estudiante.validarEdad(fechaNacimiento);

        estudiante.nombre = nombre;
        estudiante.apellido = apellido;
        estudiante.documentoIdentidad = documentoIdentidad;
        estudiante.email = email;
        estudiante.fechaNacimiento = fechaNacimiento;

        return estudiante;
    }

    // Métodos de negocio
    public void actualizarInformacionContacto(Email email, Telefono telefono, String direccion) {
        if (email != null) {
            this.email = email;
        }
        if (telefono != null) {
            this.telefono = telefono;
        }
        if (direccion != null && !direccion.trim().isEmpty()) {
            this.direccion = direccion;
        }
    }

    public void desactivar() {
        this.activo = false;
    }

    public void activar() {
        this.activo = true;
    }

    public int calcularEdad() {
        return Period.between(this.fechaNacimiento, LocalDate.now()).getYears();
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    // Validaciones
    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (nombre.length() > 50) {
            throw new IllegalArgumentException("El nombre no puede exceder 50 caracteres");
        }
    }

    private void validarApellido(String apellido) {
        if (apellido == null || apellido.trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido es obligatorio");
        }
        if (apellido.length() > 50) {
            throw new IllegalArgumentException("El apellido no puede exceder 50 caracteres");
        }
    }

    private void validarEdad(LocalDate fechaNacimiento) {
        if (fechaNacimiento == null) {
            throw new IllegalArgumentException("La fecha de nacimiento es obligatoria");
        }

        int edad = Period.between(fechaNacimiento, LocalDate.now()).getYears();
        if (edad < 15) {
            throw new IllegalArgumentException("El estudiante debe tener al menos 15 años");
        }
        if (edad > 80) {
            throw new IllegalArgumentException("La edad del estudiante no puede ser mayor a 80 años");
        }
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public DocumentoIdentidad getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public Email getEmail() {
        return email;
    }

    public Telefono getTelefono() {
        return telefono;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public boolean isActivo() {
        return activo;
    }
}

