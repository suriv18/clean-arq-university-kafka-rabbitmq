package org.softprimesolutions.cleanarquniversity.domain.service;

import org.softprimesolutions.cleanarquniversity.domain.entity.Curso;
import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;
import org.softprimesolutions.cleanarquniversity.domain.entity.Matricula;
import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.repository.CursoRepository;
import org.softprimesolutions.cleanarquniversity.domain.repository.MatriculaRepository;
import org.softprimesolutions.cleanarquniversity.domain.repository.SeccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Domain Service: Validación de Matrícula
 *
 * Contiene lógica de validación que involucra múltiples agregados
 * Este servicio pertenece a la capa de dominio porque contiene reglas de negocio
 *
 * NOTA ARQUITECTURA: Ahora usa SeccionRepository ya que Seccion es Aggregate Root
 * (adaptado a la estructura de la BD).
 */
@Service
public class MatriculaValidationService {

    private final CursoRepository cursoRepository;
    private final SeccionRepository seccionRepository;
    private final MatriculaRepository matriculaRepository;

    public MatriculaValidationService(
            CursoRepository cursoRepository,
            SeccionRepository seccionRepository,
            MatriculaRepository matriculaRepository) {
        this.cursoRepository = cursoRepository;
        this.seccionRepository = seccionRepository;
        this.matriculaRepository = matriculaRepository;
    }

    /**
     * Valida si un estudiante puede matricularse en un curso
     * Verifica prerequisitos del curso
     *
     * @param estudiante El estudiante que desea matricularse
     * @param seccion La sección en la que desea matricularse
     */
    public void validarPrerequisitos(Estudiante estudiante, Seccion seccion) {
        // Obtener el curso de la sección
        Curso curso = cursoRepository.buscarPorId(seccion.getCursoId())
            .orElseThrow(() -> new BusinessRuleException("Curso no encontrado"));

        // Si el curso no tiene prerequisitos, aprobar
        if (!curso.tienePrerequisitos()) {
            return;
        }

        // Obtener las matrículas aprobadas del estudiante
        List<Matricula> matriculasEstudiante =
            matriculaRepository.buscarPorEstudianteId(estudiante.getId());

        // Verificar que el estudiante haya aprobado todos los prerequisitos
        for (Long prerequisitoId : curso.getPrerequisitosIds()) {
            boolean haAprobadoPrerequisito = false;

            // Revisar todas las matrículas del estudiante
            for (Matricula matricula : matriculasEstudiante) {
                // Obtener la sección de la matrícula
                Seccion seccionMatriculada = seccionRepository.buscarPorId(matricula.getSeccionId())
                    .orElse(null);

                if (seccionMatriculada != null &&
                    seccionMatriculada.getCursoId().equals(prerequisitoId) &&
                    matricula.estaPagada()) {
                    haAprobadoPrerequisito = true;
                    break;
                }
            }

            if (!haAprobadoPrerequisito) {
                Curso prerequisito = cursoRepository.buscarPorId(prerequisitoId)
                    .orElseThrow(() -> new BusinessRuleException("Prerequisito no encontrado"));

                throw new BusinessRuleException(
                    "El estudiante no ha aprobado el prerequisito: " + prerequisito.getNombre()
                );
            }
        }
    }

    /**
     * Valida que el estudiante no exceda el límite de créditos por período
     *
     * @param estudiante El estudiante que desea matricularse
     * @param seccion La sección en la que desea matricularse
     */
    public void validarLimiteCreditos(Estudiante estudiante, Seccion seccion) {
        final int CREDITOS_MAXIMOS_POR_PERIODO = 24;

        // Obtener todas las matrículas activas del estudiante en este período
        List<Matricula> matriculasActivas = matriculaRepository
            .buscarPorEstudianteYPeriodo(estudiante.getId(), seccion.getPeriodoAcademico())
            .stream()
            .filter(Matricula::estaActiva)
            .toList();

        // Sumar créditos actuales
        int creditosActuales = 0;
        for (Matricula matricula : matriculasActivas) {
            // Buscar la sección y luego su curso
            Seccion seccionMatriculada = seccionRepository.buscarPorId(matricula.getSeccionId())
                .orElseThrow(() -> new BusinessRuleException(
                    "Seccion no encontrada: " + matricula.getSeccionId()
                ));

            Curso cursoMatriculado = cursoRepository.buscarPorId(seccionMatriculada.getCursoId())
                .orElseThrow(() -> new BusinessRuleException(
                    "Curso no encontrado para la sección: " + matricula.getSeccionId()
                ));
            creditosActuales += cursoMatriculado.getCreditos();
        }

        // Obtener créditos del nuevo curso
        Curso nuevoCurso = cursoRepository.buscarPorId(seccion.getCursoId())
            .orElseThrow(() -> new BusinessRuleException("Curso no encontrado"));

        // Validar que no se exceda el límite
        if (creditosActuales + nuevoCurso.getCreditos() > CREDITOS_MAXIMOS_POR_PERIODO) {
            throw new BusinessRuleException(
                "El estudiante excedería el límite de " + CREDITOS_MAXIMOS_POR_PERIODO +
                " créditos por período académico"
            );
        }
    }
}

