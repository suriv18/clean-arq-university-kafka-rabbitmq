package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.query.BuscarSeccionesDisponiblesQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.response.SeccionResponse;
import java.util.List;

/**
 * Puerto de Entrada: Buscar Secciones Disponibles
 * Query para proceso de matrícula con filtros de capacidad, periodo, etc.
 */
public interface BuscarSeccionesDisponiblesUseCase {

    List<SeccionResponse> ejecutar(BuscarSeccionesDisponiblesQuery query);
}

