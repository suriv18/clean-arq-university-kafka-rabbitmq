package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.query.VerificarPrerequisitosQuery;

/**
 * Puerto de Entrada: Verificar Prerrequisitos
 * Valida si un estudiante cumple los prerrequisitos para un curso
 */
public interface VerificarPrerequisitosUseCase {

    boolean ejecutar(VerificarPrerequisitosQuery query);
}

