package org.softprimesolutions.cleanarquniversity.domain.entity;

import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Telefono;

import java.time.LocalDateTime;

/**
 * Aggregate Root: Profesor
 * Representa a un profesor en el sistema universitario
 */
public class Profesor extends BaseEntity<Long> implements AggregateRoot {

    private String nombre;
    private String apellido;
    private DocumentoIdentidad documentoIdentidad;
    private Email email;
    private Telefono telefono;
    private String especialidad;
    private String tituloAcademico;
    private LocalDateTime fechaRegistro;
    private boolean activo;

    private Profesor() {
        this.fechaRegistro = LocalDateTime.now();
        this.activo = true;
    }

    public static Profesor crear(
            String nombre,
            String apellido,
            DocumentoIdentidad documentoIdentidad,
            Email email,
            String especialidad,
            String tituloAcademico) {

        Profesor profesor = new Profesor();
        profesor.validarNombre(nombre);
        profesor.validarApellido(apellido);
        profesor.validarEspecialidad(especialidad);

        profesor.nombre = nombre;
        profesor.apellido = apellido;
        profesor.documentoIdentidad = documentoIdentidad;
        profesor.email = email;
        profesor.especialidad = especialidad;
        profesor.tituloAcademico = tituloAcademico;

        return profesor;
    }

    public void actualizarInformacionContacto(Email email, Telefono telefono) {
        if (email != null) {
            this.email = email;
        }
        if (telefono != null) {
            this.telefono = telefono;
        }
    }

    public void actualizarCredenciales(String especialidad, String tituloAcademico) {
        if (especialidad != null && !especialidad.trim().isEmpty()) {
            this.especialidad = especialidad;
        }
        if (tituloAcademico != null && !tituloAcademico.trim().isEmpty()) {
            this.tituloAcademico = tituloAcademico;
        }
    }

    public void desactivar() {
        this.activo = false;
    }

    public void activar() {
        this.activo = true;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
    }

    private void validarApellido(String apellido) {
        if (apellido == null || apellido.trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido es obligatorio");
        }
    }

    private void validarEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad es obligatoria");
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

    public String getEspecialidad() {
        return especialidad;
    }

    public String getTituloAcademico() {
        return tituloAcademico;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public boolean isActivo() {
        return activo;
    }
}

