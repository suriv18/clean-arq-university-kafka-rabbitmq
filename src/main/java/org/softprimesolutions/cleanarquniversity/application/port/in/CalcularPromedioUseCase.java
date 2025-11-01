package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.query.CalcularPromedioQuery;
import java.math.BigDecimal;

/**
 * Puerto de Entrada: Calcular Promedio
 * Calcula el promedio académico de un estudiante
 */
public interface CalcularPromedioUseCase {

    BigDecimal ejecutar(CalcularPromedioQuery query);
}


