package org.softprimesolutions.cleanarquniversity.application.mapper;

import org.softprimesolutions.cleanarquniversity.application.dto.response.SeccionResponse;
import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;

/**
 * Mapper para convertir Seccion (dominio) a SeccionResponse (DTO)
 * Separa el modelo de dominio de la representación externa
 */
public class SeccionMapper {

    private SeccionMapper() {
        // Constructor privado para clase utilitaria
    }

    public static SeccionResponse toResponse(Seccion seccion) {
        if (seccion == null) {
            return null;
        }

        SeccionResponse response = new SeccionResponse();
        response.setId(seccion.getId());
        response.setCursoId(seccion.getCursoId());
        response.setProfesorId(seccion.getProfesorId());
        response.setCodigo(seccion.getCodigo());
        response.setCapacidadMaxima(seccion.getCapacidadMaxima());
        response.setMatriculados(seccion.getMatriculados());
        response.setCapacidadDisponible(seccion.getCapacidadDisponible());
        response.setAula(seccion.getAula());
        response.setHorario(seccion.getHorario());
        response.setDias(seccion.getDias());
        response.setPeriodoAcademico(seccion.getPeriodoAcademico() != null ?
                seccion.getPeriodoAcademico().getValor() : null);
        response.setFechaInicio(seccion.getFechaInicio());
        response.setFechaFin(seccion.getFechaFin());
        response.setFechaRegistro(seccion.getFechaRegistro());
        response.setActivo(seccion.isActivo());

        return response;
    }
}

