package org.softprimesolutions.cleanarquniversity.application.service;

import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearCursoCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.query.VerificarPrerequisitosQuery;
import org.softprimesolutions.cleanarquniversity.application.port.in.BuscarCursoPorIdUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.CrearCursoUseCase;
import org.softprimesolutions.cleanarquniversity.application.port.in.VerificarPrerequisitosUseCase;
import org.softprimesolutions.cleanarquniversity.domain.entity.Curso;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.exception.EntityNotFoundException;
import org.softprimesolutions.cleanarquniversity.domain.repository.CarreraRepository;
import org.softprimesolutions.cleanarquniversity.domain.repository.CursoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Application Service para Curso
 * Implementa múltiples Use Cases relacionados con cursos
 */
@Service
@Transactional
public class CursoApplicationService implements
        CrearCursoUseCase,
        BuscarCursoPorIdUseCase,
        VerificarPrerequisitosUseCase {

    private final CursoRepository cursoRepository;
    private final CarreraRepository carreraRepository;

    public CursoApplicationService(
            CursoRepository cursoRepository,
            CarreraRepository carreraRepository) {
        this.cursoRepository = cursoRepository;
        this.carreraRepository = carreraRepository;
    }

    @Override
    public Curso ejecutar(CrearCursoCommand command) {
        // Validar que la carrera existe
        carreraRepository.buscarPorId(command.getCarreraId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Carrera no encontrada con ID: " + command.getCarreraId()
                ));

        // Validar que no exista un curso con el mismo código
        if (cursoRepository.existePorCodigo(command.getCodigo())) {
            throw new BusinessRuleException(
                    "Ya existe un curso con el código: " + command.getCodigo()
            );
        }

        // Crear curso (5 parámetros: carreraId, codigo, nombre, creditos, nivelSemestre)
        Curso curso = Curso.crear(
                command.getCarreraId(),
                command.getCodigo(),
                command.getNombre(),
                command.getCreditos(),
                command.getNivelSemestre()
        );

        return cursoRepository.guardar(curso);
    }

    @Override
    public Curso ejecutar(Long id) {
        return cursoRepository.buscarPorId(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Curso no encontrado con ID: " + id
                ));
    }

    // Método público auxiliar para listar cursos por carrera (usado por controller)
    public List<Curso> listarPorCarrera(Long carreraId) {
        return cursoRepository.buscarPorCarreraId(carreraId);
    }

    @Override
    public boolean ejecutar(VerificarPrerequisitosQuery query) {
        // Buscar el curso
        Curso curso = ejecutar(query.getCursoId());

        // Si el curso no tiene prerrequisitos, retornar true
        return curso.getPrerequisitosIds() == null || curso.getPrerequisitosIds().isEmpty();

        // TODO: Implementar verificación con MatriculaRepository para validar
        // que el estudiante aprobó todos los prerrequisitos del curso
    }
}

