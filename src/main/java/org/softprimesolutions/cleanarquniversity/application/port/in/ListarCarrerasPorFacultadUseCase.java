package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Carrera;
import java.util.List;

/**
 * Puerto de Entrada: Listar Carreras por Facultad
 */
public interface ListarCarrerasPorFacultadUseCase {

    List<Carrera> ejecutar(Long facultadId);
}

