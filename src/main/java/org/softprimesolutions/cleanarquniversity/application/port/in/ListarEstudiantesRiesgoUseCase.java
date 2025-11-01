package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.query.ListarEstudiantesRiesgoQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.response.EstudianteResponse;
import java.util.List;

/**
 * Puerto de Entrada: Listar Estudiantes en Riesgo Académico
 * Query para reportes de estudiantes con bajo rendimiento
 */
public interface ListarEstudiantesRiesgoUseCase {

    List<EstudianteResponse> ejecutar(ListarEstudiantesRiesgoQuery query);
}

