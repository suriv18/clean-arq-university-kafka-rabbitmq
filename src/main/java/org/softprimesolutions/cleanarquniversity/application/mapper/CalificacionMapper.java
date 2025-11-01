package org.softprimesolutions.cleanarquniversity.application.mapper;

import org.softprimesolutions.cleanarquniversity.application.dto.response.CalificacionResponse;
import org.softprimesolutions.cleanarquniversity.domain.entity.Calificacion;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre Calificacion (dominio) y CalificacionResponse (DTO)
 */
@Component
public class CalificacionMapper {

    public CalificacionResponse toResponse(Calificacion calificacion) {
        if (calificacion == null) {
            return null;
        }

        CalificacionResponse response = new CalificacionResponse();
        response.setId(calificacion.getId());
        response.setNota(calificacion.getNota());
        response.setObservacion(calificacion.getObservacion());
        response.setFechaRegistro(calificacion.getFechaRegistro());
        response.setAprobado(calificacion.estaAprobado());
        response.setCalificacionCualitativa(calificacion.getCalificacionCualitativa());

        return response;
    }
}


