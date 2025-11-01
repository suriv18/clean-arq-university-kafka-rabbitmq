package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.application.dto.command.RetirarseDeCursoCommand;

/**
 * Puerto de Entrada: Retirarse de Curso
 */
public interface RetirarseDeCursoUseCase {

    void ejecutar(RetirarseDeCursoCommand command);
}

