package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.query.ConsultarHistorialAcademicoQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.response.HistorialAcademicoResponse;

/**
 * Puerto de Entrada: Consultar Historial Académico
 * Retorna el historial completo de un estudiante con filtros opcionales
 */
public interface ConsultarHistorialAcademicoUseCase {

    HistorialAcademicoResponse ejecutar(ConsultarHistorialAcademicoQuery query);
}

