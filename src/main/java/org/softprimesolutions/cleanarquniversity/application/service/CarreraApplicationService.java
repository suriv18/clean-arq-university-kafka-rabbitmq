package org.softprimesolutions.cleanarquniversity.application.service;

import org.softprimesolutions.cleanarquniversity.application.dto.command.AgregarCarreraCommand;
import org.softprimesolutions.cleanarquniversity.application.port.in.AgregarCarreraUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarCarreraPorIdUseCase;
import org.softprimesolutions.cleanarquniversity.domain.entity.Carrera;
import org.softprimesolutions.cleanarquniversity.domain.exception.EntityNotFoundException;
import org.softprimesolutions.cleanarquniversity.domain.repository.CarreraRepository;
import org.softprimesolutions.cleanarquniversity.domain.repository.FacultadRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Application Service para Carrera
 * Implementa múltiples Use Cases relacionados con carreras
 */
@Service
@Transactional
public class CarreraApplicationService implements
        AgregarCarreraUseCase,
        BuscarCarreraPorIdUseCase {

    private final CarreraRepository carreraRepository;
    private final FacultadRepository facultadRepository;

    public CarreraApplicationService(
            CarreraRepository carreraRepository,
            FacultadRepository facultadRepository) {
        this.carreraRepository = carreraRepository;
        this.facultadRepository = facultadRepository;
    }

    @Override
    public Carrera ejecutar(AgregarCarreraCommand command) {
        // Verificar que la facultad existe
        facultadRepository.buscarPorId(command.getFacultadId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Facultad no encontrada con ID: " + command.getFacultadId()
                ));

        // Crear carrera con el orden correcto: (facultadId, nombre, duracionSemestres, descripcion)
        Carrera carrera = Carrera.crear(
            command.getFacultadId(),
            command.getNombre(),
            command.getDuracionSemestres(),
            command.getDescripcion()
        );

        return carreraRepository.guardar(carrera);
    }

    @Override
    public Carrera ejecutar(Long id) {
        return carreraRepository.buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Carrera no encontrada con ID: " + id
                ));
    }

    // Método público auxiliar para listar carreras por facultad (usado por controller)
    public List<Carrera> listarPorFacultad(Long facultadId) {
        return carreraRepository.buscarPorFacultadId(facultadId);
    }
}

