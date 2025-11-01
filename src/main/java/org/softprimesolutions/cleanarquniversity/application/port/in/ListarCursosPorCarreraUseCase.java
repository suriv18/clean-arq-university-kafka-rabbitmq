package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Curso;
import java.util.List;

/**
 * Puerto de Entrada: Listar Cursos por Carrera
 */
public interface ListarCursosPorCarreraUseCase {

    List<Curso> ejecutar(Long carreraId);
}

