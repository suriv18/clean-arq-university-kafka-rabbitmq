package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Profesor;
import java.util.List;

/**
 * Puerto de Entrada: Listar Profesores Activos
 */
public interface ListarProfesoresActivosUseCase {

    List<Profesor> ejecutar();
}

