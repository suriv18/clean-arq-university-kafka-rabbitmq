package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;
import java.util.List;

/**
 * Puerto de Entrada: Listar Secciones por Curso
 */
public interface ListarSeccionesPorCursoUseCase {

    List<Seccion> ejecutar(Long cursoId);
}


