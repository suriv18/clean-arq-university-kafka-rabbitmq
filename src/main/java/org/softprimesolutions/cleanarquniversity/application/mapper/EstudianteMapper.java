package org.softprimesolutions.cleanarquniversity.application.mapper;

import org.softprimesolutions.cleanarquniversity.application.dto.response.EstudianteResponse;
import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;

/**
 * Mapper de aplicación para convertir entidades de dominio a DTOs de respuesta
 * Separa el modelo de dominio de la representación externa
 */
public class EstudianteMapper {

    public static EstudianteResponse toResponse(Estudiante estudiante) {
        if (estudiante == null) {
            return null;
        }

        EstudianteResponse response = new EstudianteResponse();
        response.setId(estudiante.getId());
        response.setNombre(estudiante.getNombre());
        response.setApellido(estudiante.getApellido());
        response.setNombreCompleto(estudiante.getNombreCompleto());

        if (estudiante.getDocumentoIdentidad() != null) {
            response.setTipoDocumento(estudiante.getDocumentoIdentidad().getTipo().toString());
            response.setNumeroDocumento(estudiante.getDocumentoIdentidad().getNumero());
        }

        if (estudiante.getEmail() != null) {
            response.setEmail(estudiante.getEmail().getValue());
        }

        if (estudiante.getTelefono() != null) {
            response.setTelefono(estudiante.getTelefono().getNumero());
        }

        response.setFechaNacimiento(estudiante.getFechaNacimiento());
        response.setEdad(estudiante.calcularEdad());
        response.setDireccion(estudiante.getDireccion());
        response.setFechaRegistro(estudiante.getFechaRegistro());
        response.setActivo(estudiante.isActivo());

        return response;
    }
}

