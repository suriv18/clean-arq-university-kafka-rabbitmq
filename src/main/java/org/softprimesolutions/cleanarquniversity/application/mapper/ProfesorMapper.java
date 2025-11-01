package org.softprimesolutions.cleanarquniversity.application.mapper;

import org.softprimesolutions.cleanarquniversity.application.dto.response.ProfesorResponse;
import org.softprimesolutions.cleanarquniversity.domain.entity.Profesor;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir Profesor (entidad de dominio) a ProfesorResponse (DTO)
 */
public class ProfesorMapper {

    public static ProfesorResponse toResponse(Profesor profesor) {
        if (profesor == null) {
            return null;
        }

        ProfesorResponse response = new ProfesorResponse();
        response.setId(profesor.getId());
        response.setNombre(profesor.getNombre());
        response.setApellido(profesor.getApellido());
        response.setNombreCompleto(profesor.getNombreCompleto());

        if (profesor.getDocumentoIdentidad() != null) {
            response.setTipoDocumento(profesor.getDocumentoIdentidad().getTipo().toString());
            response.setNumeroDocumento(profesor.getDocumentoIdentidad().getNumero());
        }

        if (profesor.getEmail() != null) {
            response.setEmail(profesor.getEmail().getValue());
        }

        if (profesor.getTelefono() != null) {
            response.setTelefono(profesor.getTelefono().getNumero());
        }

        response.setEspecialidad(profesor.getEspecialidad());
        response.setTituloAcademico(profesor.getTituloAcademico());
        response.setFechaRegistro(profesor.getFechaRegistro());
        response.setActivo(profesor.isActivo());


        return response;
    }

    /**
     * Convierte una lista de Profesores a lista de ProfesorResponse
     */
    public static List<ProfesorResponse> toResponseList(List<Profesor> profesores) {
        if (profesores == null) {
            return null;
        }

        return profesores.stream()
            .map(ProfesorMapper::toResponse)
            .collect(Collectors.toList());
    }
}

