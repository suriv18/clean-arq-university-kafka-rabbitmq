package org.softprimesolutions.cleanarquniversity.application.service;

import lombok.extern.slf4j.Slf4j;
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
import org.softprimesolutions.cleanarquniversity.application.port.out.AuditEventPort;
import org.softprimesolutions.cleanarquniversity.application.port.out.EventPublisherPort;
import org.softprimesolutions.cleanarquniversity.domain.entity.Curso;
import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;
import org.softprimesolutions.cleanarquniversity.domain.entity.Matricula;
import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;
import org.softprimesolutions.cleanarquniversity.domain.event.CursoCambiadoEvent;
import org.softprimesolutions.cleanarquniversity.domain.event.EstudianteMatriculadoEvent;
import org.softprimesolutions.cleanarquniversity.domain.event.MatriculaCanceladaEvent;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.exception.EntityNotFoundException;
import org.softprimesolutions.cleanarquniversity.domain.repository.CursoRepository;
import org.softprimesolutions.cleanarquniversity.domain.repository.EstudianteRepository;
import org.softprimesolutions.cleanarquniversity.domain.repository.MatriculaRepository;
import org.softprimesolutions.cleanarquniversity.domain.repository.SeccionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@Transactional
public class MatriculaApplicationService implements
        RectificarMatriculaUseCase,
        RetirarseDeCursoUseCase,
        ActualizarCalificacionUseCase,
        BuscarMatriculasEstudianteUseCase {

    private final MatriculaRepository matriculaRepository;
    private final EstudianteRepository estudianteRepository;
    private final SeccionRepository seccionRepository;
    private final CursoRepository cursoRepository;
    private final EventPublisherPort eventPublisher;
    private final AuditEventPort auditEventPort;

    public MatriculaApplicationService(
            MatriculaRepository matriculaRepository,
            EstudianteRepository estudianteRepository,
            SeccionRepository seccionRepository,
            CursoRepository cursoRepository,
            EventPublisherPort eventPublisher,
            AuditEventPort auditEventPort) {
        this.matriculaRepository = matriculaRepository;
        this.estudianteRepository = estudianteRepository;
        this.seccionRepository = seccionRepository;
        this.cursoRepository = cursoRepository;
        this.eventPublisher = eventPublisher;
        this.auditEventPort = auditEventPort;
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

        // Obtener información del curso anterior
        Seccion seccionAnterior = seccionRepository.buscarPorId(matricula.getSeccionId())
                .orElseThrow(() -> new EntityNotFoundException("Sección no encontrada"));

        Curso cursoAnterior = cursoRepository.buscarPorId(seccionAnterior.getCursoId())
                .orElseThrow(() -> new EntityNotFoundException("Curso anterior no encontrado"));

        // Obtener información del estudiante
        Estudiante estudiante = estudianteRepository.buscarPorId(matricula.getEstudianteId())
                .orElseThrow(() -> new EntityNotFoundException("Estudiante no encontrado"));

        // Obtener información de la nueva sección
        Seccion seccionNueva = seccionRepository.buscarPorId(command.getNuevaSeccionId())
                .orElseThrow(() -> new EntityNotFoundException("Nueva sección no encontrada"));

        Curso cursoNuevo = cursoRepository.buscarPorId(seccionNueva.getCursoId())
                .orElseThrow(() -> new EntityNotFoundException("Curso nuevo no encontrado"));

        matriculaRepository.guardar(matricula);

        // Crear y publicar evento de cambio de curso
        CursoCambiadoEvent event = CursoCambiadoEvent.of(
                matricula.getId(),
                estudiante.getId(),
                estudiante.getNombreCompleto(),
                seccionAnterior.getId(),
                cursoAnterior.getNombre(),
                seccionNueva.getId(),
                cursoNuevo.getNombre(),
                "Rectificación de matrícula"
        );

        // Publicar a RabbitMQ para notificación inmediata
        eventPublisher.publishEvent(event);

        // Enviar a Kafka para auditoría
        auditEventPort.sendAuditEvent(event);

        log.info("Eventos de cambio de curso publicados para matrícula ID: {}", matricula.getId());
    }

    @Override
    public void ejecutar(RetirarseDeCursoCommand command) {
        Matricula matricula = buscarPorId(command.getMatriculaId());

        if (!matricula.estaActiva()) {
            throw new BusinessRuleException("La matrícula ya no está activa");
        }

        // Obtener información del estudiante y sección
        Estudiante estudiante = estudianteRepository.buscarPorId(matricula.getEstudianteId())
                .orElseThrow(() -> new EntityNotFoundException("Estudiante no encontrado"));

        Seccion seccion = seccionRepository.buscarPorId(matricula.getSeccionId())
                .orElseThrow(() -> new EntityNotFoundException("Sección no encontrada"));

        Curso curso = cursoRepository.buscarPorId(seccion.getCursoId())
                .orElseThrow(() -> new EntityNotFoundException("Curso no encontrado"));

        matricula.anular();
        matriculaRepository.guardar(matricula);

        // Crear y publicar evento de matrícula cancelada
        MatriculaCanceladaEvent event = MatriculaCanceladaEvent.of(
                matricula.getId(),
                estudiante.getId(),
                estudiante.getNombreCompleto(),
                curso.getId(),
                curso.getNombre(),
                command.getMotivo()
        );

        // Publicar a RabbitMQ para notificación inmediata
        eventPublisher.publishEvent(event);

        // Enviar a Kafka para auditoría
        auditEventPort.sendAuditEvent(event);

        log.info("Eventos de cancelación de matrícula publicados para matrícula ID: {}", matricula.getId());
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

        // Obtener información del estudiante y sección
        Estudiante estudiante = estudianteRepository.buscarPorId(matricula.getEstudianteId())
                .orElseThrow(() -> new EntityNotFoundException("Estudiante no encontrado"));

        Seccion seccion = seccionRepository.buscarPorId(matricula.getSeccionId())
                .orElseThrow(() -> new EntityNotFoundException("Sección no encontrada"));

        Curso curso = cursoRepository.buscarPorId(seccion.getCursoId())
                .orElseThrow(() -> new EntityNotFoundException("Curso no encontrado"));

        matricula.anular();
        matriculaRepository.guardar(matricula);

        // Crear y publicar evento de matrícula cancelada
        MatriculaCanceladaEvent event = MatriculaCanceladaEvent.of(
                matricula.getId(),
                estudiante.getId(),
                estudiante.getNombreCompleto(),
                curso.getId(),
                curso.getNombre(),
                "Anulación administrativa"
        );

        eventPublisher.publishEvent(event);
        auditEventPort.sendAuditEvent(event);

        log.info("Eventos de anulación de matrícula publicados para matrícula ID: {}", matriculaId);
    }

    /**
     * Crear una nueva matrícula y publicar eventos
     */
    public MatriculaResponse crearMatricula(Matricula matricula) {
        Matricula matriculaSaved = matriculaRepository.guardar(matricula);

        // Obtener información del estudiante y sección
        Estudiante estudiante = estudianteRepository.buscarPorId(matriculaSaved.getEstudianteId())
                .orElseThrow(() -> new EntityNotFoundException("Estudiante no encontrado"));

        Seccion seccion = seccionRepository.buscarPorId(matriculaSaved.getSeccionId())
                .orElseThrow(() -> new EntityNotFoundException("Sección no encontrada"));

        Curso curso = cursoRepository.buscarPorId(seccion.getCursoId())
                .orElseThrow(() -> new EntityNotFoundException("Curso no encontrado"));

        // Crear y publicar evento de estudiante matriculado
        EstudianteMatriculadoEvent event = EstudianteMatriculadoEvent.of(
                matriculaSaved.getId(),
                estudiante.getId(),
                estudiante.getNombreCompleto(),
                estudiante.getEmail().getValue(),
                curso.getId(),
                curso.getNombre(),
                seccion.getCodigo()
        );

        // Publicar a RabbitMQ para notificación inmediata por email
        eventPublisher.publishEmailNotification(event);

        // Enviar a Kafka para auditoría
        auditEventPort.sendAuditEvent(event);

        log.info("Eventos de nueva matrícula publicados para estudiante: {} en curso: {}",
                estudiante.getNombreCompleto(),
                curso.getNombre());

        return MatriculaMapper.toResponse(matriculaSaved);
    }
}

