package org.softprimesolutions.cleanarquniversity.application.port.in;

import org.softprimesolutions.cleanarquniversity.domain.entity.Facultad;
import java.util.List;

/**
 * Puerto de Entrada: Listar Facultades Activas
 */
public interface ListarFacultadesActivasUseCase {

    List<Facultad> ejecutar();
}

