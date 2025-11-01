package org.softprimesolutions.cleanarquniversity.application.mapper;

import org.softprimesolutions.cleanarquniversity.application.dto.response.MatriculaResponse;
import org.softprimesolutions.cleanarquniversity.domain.entity.Calificacion;
import org.softprimesolutions.cleanarquniversity.domain.entity.Matricula;
import org.softprimesolutions.cleanarquniversity.domain.entity.Pago;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir Matricula (entidad de dominio) a MatriculaResponse (DTO)
 */
public class MatriculaMapper {

    public static MatriculaResponse toResponse(Matricula matricula) {
        if (matricula == null) {
            return null;
        }

        MatriculaResponse response = new MatriculaResponse();
        response.setId(matricula.getId());
        response.setEstudianteId(matricula.getEstudianteId());
        response.setSeccionId(matricula.getSeccionId());
        response.setFechaMatricula(matricula.getFechaMatricula());
        response.setEstado(matricula.getEstado().toString());
        response.setFechaRegistro(matricula.getFechaRegistro());

        // Mapear costo
        if (matricula.getCosto() != null) {
            response.setCosto(matricula.getCosto().getMonto());
            response.setMoneda(matricula.getCosto().getMoneda());
        }

        // Calcular totales
        response.setTotalPagado(matricula.calcularTotalPagado().getMonto());
        response.setSaldoPendiente(matricula.calcularSaldoPendiente().getMonto());

        // Mapear pagos (entidades hijas del agregado)
        if (matricula.getPagos() != null) {
            List<MatriculaResponse.PagoDTO> pagosDTOs = matricula.getPagos().stream()
                .map(MatriculaMapper::toPagoDTO)
                .collect(Collectors.toList());
            response.setPagos(pagosDTOs);
        }

        // Mapear calificación (entidad hija del agregado)
        matricula.getCalificacion().ifPresent(calificacion ->
            response.setCalificacion(toCalificacionDTO(calificacion))
        );

        return response;
    }

    /**
     * Convierte un Pago (entidad) a PagoDTO (DTO anidado)
     */
    public static MatriculaResponse.PagoDTO toPagoDTO(Pago pago) {
        if (pago == null) {
            return null;
        }

        MatriculaResponse.PagoDTO dto = new MatriculaResponse.PagoDTO();
        dto.setId(pago.getId());
        dto.setFechaPago(pago.getFechaPago());

        if (pago.getMonto() != null) {
            dto.setMonto(pago.getMonto().getMonto());
            dto.setMoneda(pago.getMonto().getMoneda());
        }

        dto.setMetodoPago(pago.getMetodoPago());
        dto.setReferencia(pago.getReferencia());
        dto.setEstado(pago.getEstado().toString());
        dto.setFechaRegistro(pago.getFechaRegistro());

        return dto;
    }

    /**
     * Convierte una Calificacion (entidad) a CalificacionDTO (DTO anidado)
     */
    public static MatriculaResponse.CalificacionDTO toCalificacionDTO(Calificacion calificacion) {
        if (calificacion == null) {
            return null;
        }

        MatriculaResponse.CalificacionDTO dto = new MatriculaResponse.CalificacionDTO();
        dto.setId(calificacion.getId());
        dto.setNota(calificacion.getNota());
        dto.setCalificacionCualitativa(calificacion.getCalificacionCualitativa());
        dto.setAprobado(calificacion.estaAprobado());
        dto.setObservacion(calificacion.getObservacion());
        dto.setFechaRegistro(calificacion.getFechaRegistro());

        return dto;
    }

    /**
     * Convierte una lista de Matrículas a lista de MatriculaResponse
     */
    public static List<MatriculaResponse> toResponseList(List<Matricula> matriculas) {
        if (matriculas == null) {
            return null;
        }

        return matriculas.stream()
            .map(MatriculaMapper::toResponse)
            .collect(Collectors.toList());
    }
}

