package org.softprimesolutions.cleanarquniversity.application.service;

import org.softprimesolutions.cleanarquniversity.application.dto.command.AgregarSeccionCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CambiarAulaSeccionCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CambiarHorarioSeccionCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.query.BuscarSeccionesDisponiblesQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.response.SeccionResponse;
import org.softprimesolutions.cleanarquniversity.application.mapper.SeccionMapper;
import org.softprimesolutions.cleanarquniversity.application.port.in.AgregarSeccionUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarSeccionPorIdUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarSeccionesDisponiblesUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.CambiarAulaSeccionUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.CambiarHorarioSeccionUseCase;
import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;
import org.softprimesolutions.cleanarquniversity.domain.exception.EntityNotFoundException;
import org.softprimesolutions.cleanarquniversity.domain.repository.SeccionRepository;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.PeriodoAcademico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class SeccionApplicationService implements
        AgregarSeccionUseCase,
        BuscarSeccionPorIdUseCase,
        CambiarAulaSeccionUseCase,
        CambiarHorarioSeccionUseCase,
        BuscarSeccionesDisponiblesUseCase {

    private final SeccionRepository seccionRepository;

    public SeccionApplicationService(SeccionRepository seccionRepository) {
        this.seccionRepository = seccionRepository;
    }

    @Override
    public Seccion ejecutar(AgregarSeccionCommand command) {
        PeriodoAcademico periodo = new PeriodoAcademico(command.getAnio() + "-" + command.getSemestre());

        Seccion seccion = Seccion.crear(
                command.getCursoId(),
                command.getProfesorId(),
                command.getCodigo(),
                command.getCapacidadMaxima(),
                periodo
        );

        if (command.getAula() != null || command.getHorario() != null || command.getDias() != null) {
            seccion.configurarHorario(
                    command.getAula(),
                    command.getHorario(),
                    command.getDias()
            );
        }

        return seccionRepository.guardar(seccion);
    }

    @Override
    public Seccion ejecutar(Long id) {
        return seccionRepository.buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Sección no encontrada con ID: " + id
                ));
    }

    // Método público para listar secciones por curso (usado por controller)
    public List<Seccion> listarPorCurso(Long cursoId) {
        return seccionRepository.buscarPorCursoId(cursoId);
    }

    @Override
    public void ejecutar(CambiarAulaSeccionCommand command) {
        Seccion seccion = ejecutar(command.getSeccionId());

        seccion.configurarHorario(
                command.getNuevaAula(),
                seccion.getHorario(),
                seccion.getDias()
        );

        seccionRepository.guardar(seccion);
    }

    @Override
    public void ejecutar(CambiarHorarioSeccionCommand command) {
        Seccion seccion = ejecutar(command.getSeccionId());

        if (command.getNuevosHorarios() != null && !command.getNuevosHorarios().isEmpty()) {
            String dias = command.getNuevosHorarios().stream()
                    .map(CambiarHorarioSeccionCommand.BloqueHorario::getDia)
                    .distinct()
                    .collect(Collectors.joining("-"));

            CambiarHorarioSeccionCommand.BloqueHorario primerBloque = command.getNuevosHorarios().getFirst();
            String horario = primerBloque.getHoraInicio() + "-" + primerBloque.getHoraFin();

            seccion.configurarHorario(
                    seccion.getAula(),
                    horario,
                    dias
            );
        }

        seccionRepository.guardar(seccion);
    }

    @Override
    public List<SeccionResponse> ejecutar(BuscarSeccionesDisponiblesQuery query) {
        PeriodoAcademico periodo = new PeriodoAcademico(query.getPeriodoAcademico());

        List<Seccion> secciones = seccionRepository.buscarPorCursoYPeriodo(
                query.getCursoId(),
                periodo
        );

        if (query.getSoloConCapacidad() != null && query.getSoloConCapacidad()) {
            secciones = secciones.stream()
                    .filter(Seccion::tieneCapacidadDisponible)
                    .toList();
        }

        if (query.getProfesorId() != null) {
            secciones = secciones.stream()
                    .filter(s -> s.getProfesorId().equals(query.getProfesorId()))
                    .toList();
        }

        if (query.getDias() != null) {
            secciones = secciones.stream()
                    .filter(s -> s.getDias() != null && s.getDias().contains(query.getDias()))
                    .toList();
        }

        return secciones.stream()
                .map(SeccionMapper::toResponse)
                .toList();
    }
}

