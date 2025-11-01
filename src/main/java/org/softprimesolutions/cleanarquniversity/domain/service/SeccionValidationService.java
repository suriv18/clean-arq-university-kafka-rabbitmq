package org.softprimesolutions.cleanarquniversity.domain.service;

import org.softprimesolutions.cleanarquniversity.domain.entity.Profesor;
import org.softprimesolutions.cleanarquniversity.domain.entity.Seccion;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.repository.ProfesorRepository;
import org.softprimesolutions.cleanarquniversity.domain.repository.SeccionRepository;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.PeriodoAcademico;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Domain Service: Validación de Sección
 *
 * Contiene lógica de validación que involucra múltiples agregados relacionados con secciones
 * Este servicio pertenece a la capa de dominio porque contiene reglas de negocio
 */
@Service
public class SeccionValidationService {

    private final SeccionRepository seccionRepository;
    private final ProfesorRepository profesorRepository;

    public SeccionValidationService(
            SeccionRepository seccionRepository,
            ProfesorRepository profesorRepository) {
        this.seccionRepository = seccionRepository;
        this.profesorRepository = profesorRepository;
    }

    /**
     * Valida que un profesor pueda dictar una nueva sección
     * Verifica que el profesor esté activo y no exceda la carga académica
     *
     * @param profesorId ID del profesor
     * @param periodo Periodo académico
     */
    public void validarCargaAcademicaProfesor(Long profesorId, PeriodoAcademico periodo) {
        final int MAX_SECCIONES_POR_PERIODO = 6;

        // Verificar que el profesor existe y está activo
        Profesor profesor = profesorRepository.buscarPorId(profesorId)
            .orElseThrow(() -> new BusinessRuleException("Profesor no encontrado"));

        if (!profesor.isActivo()) {
            throw new BusinessRuleException(
                "El profesor " + profesor.getNombreCompleto() + " no está activo"
            );
        }

        // Contar secciones del profesor en el periodo
        List<Seccion> seccionesProfesor = seccionRepository.buscarPorProfesorId(profesorId)
            .stream()
            .filter(s -> s.getPeriodoAcademico().equals(periodo))
            .filter(Seccion::isActivo)
            .toList();

        if (seccionesProfesor.size() >= MAX_SECCIONES_POR_PERIODO) {
            throw new BusinessRuleException(
                "El profesor " + profesor.getNombreCompleto() +
                " ya tiene " + MAX_SECCIONES_POR_PERIODO + " secciones en el periodo " +
                periodo.getValor() + ". No puede asumir más cursos."
            );
        }
    }

    /**
     * Valida que no exista conflicto de horario para un profesor
     *
     * @param profesorId ID del profesor
     * @param periodo Periodo académico
     * @param dias Días de la nueva sección (Ej: "LUN-MIE-VIE")
     * @param horario Horario de la nueva sección (Ej: "08:00-10:00")
     */
    public void validarConflictoHorarioProfesor(
            Long profesorId,
            PeriodoAcademico periodo,
            String dias,
            String horario) {

        if (dias == null || horario == null) {
            return; // No hay horario definido aún
        }

        // Obtener todas las secciones del profesor en el periodo
        List<Seccion> seccionesProfesor = seccionRepository.buscarPorProfesorId(profesorId)
            .stream()
            .filter(s -> s.getPeriodoAcademico().equals(periodo))
            .filter(Seccion::isActivo)
            .toList();

        // Verificar conflictos (validación simple por ahora)
        for (Seccion seccion : seccionesProfesor) {
            if (seccion.getDias() != null && seccion.getHorario() != null) {
                // Verificar si hay días en común
                if (tienenDiasEnComun(dias, seccion.getDias())) {
                    // Verificar si hay solapamiento de horario
                    if (horario.equals(seccion.getHorario())) {
                        throw new BusinessRuleException(
                            "El profesor ya tiene una sección en el mismo horario: " +
                            seccion.getDias() + " " + seccion.getHorario()
                        );
                    }
                }
            }
        }
    }

    /**
     * Valida que la capacidad de una sección sea razonable según el aula
     *
     * @param capacidad Capacidad propuesta
     * @param aula Aula asignada
     */
    public void validarCapacidadAula(int capacidad, String aula) {
        // Regla de negocio: capacidades típicas según tipo de aula
        if (aula != null) {
            if (aula.toUpperCase().contains("LAB") && capacidad > 30) {
                throw new BusinessRuleException(
                    "Los laboratorios no deben tener más de 30 estudiantes por razones de seguridad"
                );
            }

            if (aula.toUpperCase().contains("AUDITORIO") && capacidad > 150) {
                throw new BusinessRuleException(
                    "Los auditorios tienen capacidad máxima de 150 personas"
                );
            }

            if (aula.toUpperCase().contains("TALLER") && capacidad > 25) {
                throw new BusinessRuleException(
                    "Los talleres no deben tener más de 25 estudiantes"
                );
            }
        }
    }

    /**
     * Verifica si dos conjuntos de días tienen días en común
     */
    private boolean tienenDiasEnComun(String dias1, String dias2) {
        if (dias1 == null || dias2 == null) {
            return false;
        }

        String[] arrayDias1 = dias1.toUpperCase().split("-");
        String[] arrayDias2 = dias2.toUpperCase().split("-");

        for (String dia1 : arrayDias1) {
            for (String dia2 : arrayDias2) {
                if (dia1.trim().equals(dia2.trim())) {
                    return true;
                }
            }
        }

        return false;
    }
}

