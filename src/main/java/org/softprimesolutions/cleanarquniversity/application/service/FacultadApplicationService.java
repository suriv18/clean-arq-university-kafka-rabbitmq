package org.softprimesolutions.cleanarquniversity.application.service;

import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearFacultadCommand;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarFacultadPorIdUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.CrearFacultadUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.ListarFacultadesActivasUseCase;
import org.softprimesolutions.cleanarquniversity.domain.entity.Facultad;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.exception.EntityNotFoundException;
import org.softprimesolutions.cleanarquniversity.domain.repository.FacultadRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Application Service para Facultad
 * Implementa múltiples Use Cases relacionados con facultades
 */
@Service
@Transactional
public class FacultadApplicationService implements
        CrearFacultadUseCase,
        BuscarFacultadPorIdUseCase,
        ListarFacultadesActivasUseCase {

    private final FacultadRepository facultadRepository;

    public FacultadApplicationService(FacultadRepository facultadRepository) {
        this.facultadRepository = facultadRepository;
    }

    @Override
    public Facultad ejecutar(CrearFacultadCommand command) {
        // Validar que no exista una facultad con el mismo nombre
        if (facultadRepository.buscarPorNombre(command.getNombre()).isPresent()) {
            throw new BusinessRuleException(
                    "Ya existe una facultad con el nombre: " + command.getNombre()
            );
        }

        // Crear facultad
        Facultad facultad = Facultad.crear(
            command.getNombre(),
            command.getDescripcion()
        );

        // Configurar información adicional (ubicacion, decano)
        if (command.getUbicacion() != null || command.getDecano() != null) {
            facultad.actualizarInformacion(
                command.getUbicacion(),
                command.getDecano()
            );
        }

        return facultadRepository.guardar(facultad);
    }

    @Override
    public Facultad ejecutar(Long id) {
        return facultadRepository.buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Facultad no encontrada con ID: " + id
                ));
    }

    @Override
    public List<Facultad> ejecutar() {
        return facultadRepository.listarActivas();
    }
}

