package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.query.BuscarEstudianteQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.response.EstudianteResponse;
import java.util.List;

/**
 * Puerto de Entrada: Buscar Estudiantes con Filtros
 * Query compleja con múltiples criterios de búsqueda
 */
public interface BuscarEstudiantesUseCase {

    List<EstudianteResponse> ejecutar(BuscarEstudianteQuery query);
}