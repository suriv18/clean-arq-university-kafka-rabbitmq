package org.softprimesolutions.cleanarquniversity.application.service;

import org.softprimesolutions.cleanarquniversity.application.dto.command.ActualizarCalificacionCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.RectificarMatriculaCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.command.RetirarseDeCursoCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.query.BuscarMatriculasEstudianteQuery;
import org.softprimesolutions.cleanarquniversity.application.dto.response.MatriculaResponse;
import org.softprimesolutions.cleanarquniversity.application.mapper.MatriculaMapper;
import org.softprimesolutions.cleanarquniversity.application.port.in.ActualizarCalificacionUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarMatriculasEstudianteUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.RectificarMatriculaUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.RetirarseDeCursoUseCase;
import org.softprimesolutions.cleanarquniversity.domain.entity.Matricula;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.exception.EntityNotFoundException;
import org.softprimesolutions.cleanarquniversity.domain.repository.MatriculaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MatriculaApplicationService implements
        RectificarMatriculaUseCase,
        RetirarseDeCursoUseCase,
        ActualizarCalificacionUseCase,
        BuscarMatriculasEstudianteUseCase {

    private final MatriculaRepository matriculaRepository;

    public MatriculaApplicationService(MatriculaRepository matriculaRepository) {
        this.matriculaRepository = matriculaRepository;
    }

    private Matricula buscarPorId(Long matriculaId) {
        return matriculaRepository.buscarPorId(matriculaId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Matrícula no encontrada con ID: " + matriculaId
                ));
    }

    @Override
    public void ejecutar(RectificarMatriculaCommand command) {
        Matricula matricula = buscarPorId(command.getMatriculaActualId());

        if (!matricula.estaActiva()) {
            throw new BusinessRuleException("La matrícula no está activa");
        }

        matriculaRepository.guardar(matricula);
    }

    @Override
    public void ejecutar(RetirarseDeCursoCommand command) {
        Matricula matricula = buscarPorId(command.getMatriculaId());

        if (!matricula.estaActiva()) {
            throw new BusinessRuleException("La matrícula ya no está activa");
        }

        matricula.anular();
        matriculaRepository.guardar(matricula);
    }

    @Override
    public void ejecutar(ActualizarCalificacionCommand command) {
    }

    @Override
    public List<MatriculaResponse> ejecutar(BuscarMatriculasEstudianteQuery query) {
        List<Matricula> matriculas = matriculaRepository.buscarPorEstudianteId(query.getEstudianteId());

        if (query.getSoloActivas() != null && query.getSoloActivas()) {
            matriculas = matriculas.stream()
                    .filter(Matricula::estaActiva)
                    .toList();
        }

        return matriculas.stream()
                .map(MatriculaMapper::toResponse)
                .toList();
    }

    public void anularMatricula(Long matriculaId) {
        Matricula matricula = buscarPorId(matriculaId);
        matricula.anular();
        matriculaRepository.guardar(matricula);
    }
}

