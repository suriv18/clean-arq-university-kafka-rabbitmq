package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.query.BuscarProfesorQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.response.ProfesorResponse;
import java.util.List;

/**
 * Puerto de Entrada: Buscar Profesores con Filtros
 * Query compleja con múltiples criterios de búsqueda
 */
public interface BuscarProfesoresUseCase {

    List<ProfesorResponse> ejecutar(BuscarProfesorQuery query);
}

