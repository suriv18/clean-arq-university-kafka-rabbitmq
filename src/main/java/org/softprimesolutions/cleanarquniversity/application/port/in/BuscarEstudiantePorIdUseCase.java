package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;

/**
 * Puerto de Entrada: Buscar Estudiante por ID
 */
public interface BuscarEstudiantePorIdUseCase {

    Estudiante ejecutar(Long id);
}