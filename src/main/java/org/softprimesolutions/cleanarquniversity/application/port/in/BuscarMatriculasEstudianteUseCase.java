package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.query.BuscarMatriculasEstudianteQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.response.MatriculaResponse;
import java.util.List;

/**
 * Puerto de Entrada: Buscar Matrículas de un Estudiante
 * Query para consultar todas las matrículas de un estudiante con filtros
 */
public interface BuscarMatriculasEstudianteUseCase {

    List<MatriculaResponse> ejecutar(BuscarMatriculasEstudianteQuery query);
}

