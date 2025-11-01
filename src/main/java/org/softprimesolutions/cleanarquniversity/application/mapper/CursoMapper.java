package org.softprimesolutions.cleanarquniversity.application.mapper;

import org.softprimesolutions.cleanarquniversity.application.dto.response.CursoResponse;
import org.softprimesolutions.cleanarquniversity.domain.entity.Curso;
import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir Curso (entidad de dominio) a CursoResponse (DTO)
 */
public class CursoMapper {

    private CursoMapper() {
        // Constructor privado para clase utilitaria
    }

    public static CursoResponse toResponse(Curso curso) {
        if (curso == null) {
            return null;
        }

        CursoResponse response = new CursoResponse();
        response.setId(curso.getId());
        response.setCarreraId(curso.getCarreraId());
        response.setCodigo(curso.getCodigo());
        response.setNombre(curso.getNombre());
        response.setDescripcion(curso.getDescripcion());
        response.setCreditos(curso.getCreditos());
        response.setNivelSemestre(curso.getNivelSemestre());
        response.setFechaRegistro(curso.getFechaRegistro());
        response.setActivo(curso.isActivo());

        // Mapear prerequisitos
        if (curso.getPrerequisitosIds() != null) {
            response.setPrerequisitosIds(curso.getPrerequisitosIds());
        }

        // NOTA: Las secciones NO se cargan aquí porque Seccion es un Aggregate Root independiente
        // Si se necesitan las secciones, deben consultarse mediante SeccionRepository.buscarPorCursoId()
        // y mapearse en la capa de servicio de aplicación

        return response;
    }

    /**
     * Convierte una Seccion (entidad) a SeccionDTO (DTO anidado)
     */
    public static CursoResponse.SeccionDTO toSeccionDTO(Seccion seccion) {
        if (seccion == null) {
            return null;
        }

        CursoResponse.SeccionDTO dto = new CursoResponse.SeccionDTO();
        dto.setId(seccion.getId());
        dto.setProfesorId(seccion.getProfesorId());
        dto.setCodigo(seccion.getCodigo());
        dto.setCapacidadMaxima(seccion.getCapacidadMaxima());
        dto.setMatriculados(seccion.getMatriculados());
        dto.setDisponibles(seccion.getCapacidadDisponible());
        dto.setAula(seccion.getAula());
        dto.setHorario(seccion.getHorario());
        dto.setDias(seccion.getDias());
        dto.setActivo(seccion.isActivo());

        // Formatear periodo académico
        if (seccion.getPeriodoAcademico() != null) {
            dto.setPeriodoAcademico(seccion.getPeriodoAcademico().getValor());
        }

        return dto;
    }

    /**
     * Convierte una lista de Cursos a lista de CursoResponse
     */
    public static List<CursoResponse> toResponseList(List<Curso> cursos) {
        if (cursos == null || cursos.isEmpty()) {
            return List.of();
        }

        return cursos.stream()
            .map(CursoMapper::toResponse)
            .collect(Collectors.toList());
    }
}

