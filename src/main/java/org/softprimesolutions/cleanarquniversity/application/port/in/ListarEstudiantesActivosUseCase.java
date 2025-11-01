package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;
import java.util.List;

/**
 * Puerto de Entrada: Listar Estudiantes Activos
 */
public interface ListarEstudiantesActivosUseCase {

    List<Estudiante> ejecutar();
}


