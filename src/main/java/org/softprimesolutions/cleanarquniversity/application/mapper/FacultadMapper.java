package org.softprimesolutions.cleanarquniversity.application.mapper;

import org.softprimesolutions.cleanarquniversity.application.dto.response.FacultadResponse;
import org.softprimesolutions.cleanarquniversity.domain.entity.Carrera;
import org.softprimesolutions.cleanarquniversity.domain.entity.Facultad;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir Facultad (entidad de dominio) a FacultadResponse (DTO)
 */
public class FacultadMapper {

    public static FacultadResponse toResponse(Facultad facultad) {
        if (facultad == null) {
            return null;
        }

        FacultadResponse response = new FacultadResponse();
        response.setId(facultad.getId());
        response.setNombre(facultad.getNombre());
        response.setDescripcion(facultad.getDescripcion());
        response.setUbicacion(facultad.getUbicacion());
        response.setDecano(facultad.getDecano());
        response.setFechaRegistro(facultad.getFechaRegistro());
        response.setActivo(facultad.isActivo());

        // NOTA: Las carreras NO se mapean aquí porque Facultad no tiene List<Carrera> en el dominio
        // Por diseño arquitectónico, las carreras se consultan separadamente vía CarreraRepository
        // Si necesitas las carreras, usa CarreraApplicationService.listarPorFacultad(facultadId)

        return response;
    }

    /**
     * Convierte una Carrera (entidad) a CarreraDTO (DTO anidado)
     */
    public static FacultadResponse.CarreraDTO toCarreraDTO(Carrera carrera) {
        if (carrera == null) {
            return null;
        }

        FacultadResponse.CarreraDTO dto = new FacultadResponse.CarreraDTO();
        dto.setId(carrera.getId());
        dto.setNombre(carrera.getNombre());
        dto.setDescripcion(carrera.getDescripcion());
        dto.setDuracionSemestres(carrera.getDuracionSemestres());
        dto.setTituloOtorgado(carrera.getTituloOtorgado());
        dto.setActivo(carrera.isActivo());

        return dto;
    }

    /**
     * Convierte una lista de Facultades a lista de FacultadResponse
     */
    public static List<FacultadResponse> toResponseList(List<Facultad> facultades) {
        if (facultades == null) {
            return null;
        }

        return facultades.stream()
            .map(FacultadMapper::toResponse)
            .collect(Collectors.toList());
    }
}

