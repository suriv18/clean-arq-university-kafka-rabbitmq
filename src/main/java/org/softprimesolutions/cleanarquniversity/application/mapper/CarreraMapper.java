package org.softprimesolutions.cleanarquniversity.application.mapper;

import org.softprimesolutions.cleanarquniversity.application.dto.response.CarreraResponse;
import org.softprimesolutions.cleanarquniversity.domain.entity.Carrera;

/**
 * Mapper para convertir Carrera (dominio) a CarreraResponse (DTO)
 * Separa el modelo de dominio de la representación externa
 */
public class CarreraMapper {

    private CarreraMapper() {
        // Constructor privado para clase utilitaria
    }

    public static CarreraResponse toResponse(Carrera carrera) {
        if (carrera == null) {
            return null;
        }

        CarreraResponse response = new CarreraResponse();
        response.setId(carrera.getId());
        response.setFacultadId(carrera.getFacultadId());
        response.setNombre(carrera.getNombre());
        response.setDescripcion(carrera.getDescripcion());
        response.setDuracionSemestres(carrera.getDuracionSemestres());
        response.setTituloOtorgado(carrera.getTituloOtorgado());
        response.setFechaRegistro(carrera.getFechaRegistro());
        response.setActivo(carrera.isActivo());

        return response;
    }
}

