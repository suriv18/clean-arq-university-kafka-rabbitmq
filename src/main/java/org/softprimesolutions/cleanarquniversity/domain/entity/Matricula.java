package org.softprimesolutions.cleanarquniversity.domain.entity;

import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Dinero;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Aggregate Root: Matricula
 * Representa la matrícula de un estudiante en una sección de curso
 * Gestiona sus propios pagos y calificaciones como parte del mismo límite transaccional
 */
public class Matricula extends BaseEntity<Long> implements AggregateRoot {

    private Long estudianteId;  // Referencia a Estudiante (otro agregado)
    private Long seccionId;     // Referencia a Seccion
    private LocalDate fechaMatricula;
    private EstadoMatricula estado;
    private Dinero costo;
    private List<Pago> pagos;           // Entidades hijas del agregado
    private Calificacion calificacion;   // Entidad hija del agregado
    private LocalDateTime fechaRegistro;

    private Matricula() {
        this.fechaRegistro = LocalDateTime.now();
        this.fechaMatricula = LocalDate.now();
        this.estado = EstadoMatricula.PENDIENTE;
        this.pagos = new ArrayList<>();
    }

    public static Matricula crear(
            Long estudianteId,
            Long seccionId,
            Dinero costo) {

        Matricula matricula = new Matricula();
        matricula.validarEstudianteId(estudianteId);
        matricula.validarSeccionId(seccionId);
        matricula.validarCosto(costo);

        matricula.estudianteId = estudianteId;
        matricula.seccionId = seccionId;
        matricula.costo = costo;

        return matricula;
    }

    // Gestión de Pagos (parte del agregado)
    public Pago registrarPago(Dinero monto, String metodoPago) {
        if (this.estado == EstadoMatricula.ANULADO) {
            throw new BusinessRuleException("No se puede registrar pago en una matrícula anulada");
        }

        Pago pago = Pago.crear(monto, metodoPago);
        this.pagos.add(pago);

        // Si la suma de pagos cubre el costo, marcar como pagado
        Dinero totalPagado = calcularTotalPagado();
        if (totalPagado.esMayorOIgualQue(this.costo)) {
            this.estado = EstadoMatricula.PAGADO;
        }

        return pago;
    }

    public Dinero calcularTotalPagado() {
        if (pagos.isEmpty()) {
            return new Dinero(0.0);
        }

        return pagos.stream()
            .filter(p -> p.getEstado() == Pago.EstadoPago.PROCESADO)
            .map(Pago::getMonto)
            .reduce(Dinero::sumar)
            .orElse(new Dinero(0.0));
    }

    public Dinero calcularSaldoPendiente() {
        return costo.restar(calcularTotalPagado());
    }

    // Gestión de Calificación (parte del agregado)
    public Calificacion crearCalificacion() {
        if (!estaPagada()) {
            throw new BusinessRuleException(
                "No se puede registrar calificación en una matrícula no pagada"
            );
        }

        if (this.calificacion != null) {
            throw new BusinessRuleException(
                "La matrícula ya tiene una calificación registrada"
            );
        }

        this.calificacion = Calificacion.crear();
        return this.calificacion;
    }

    public void completar() {
        if (this.estado != EstadoMatricula.PAGADO) {
            throw new BusinessRuleException("Solo se pueden completar matrículas pagadas");
        }
        if (this.calificacion == null || !this.calificacion.tieneNota()) {
            throw new BusinessRuleException("La matrícula debe tener una calificación para ser completada");
        }
        this.estado = EstadoMatricula.COMPLETADO;
    }

    public void anular() {
        if (this.estado == EstadoMatricula.COMPLETADO) {
            throw new BusinessRuleException("No se puede anular una matrícula completada");
        }
        this.estado = EstadoMatricula.ANULADO;
    }

    public boolean estaPagada() {
        return this.estado == EstadoMatricula.PAGADO || this.estado == EstadoMatricula.COMPLETADO;
    }

    public boolean estaActiva() {
        return this.estado != EstadoMatricula.ANULADO;
    }

    private void validarEstudianteId(Long estudianteId) {
        if (estudianteId == null) {
            throw new IllegalArgumentException("El ID del estudiante es obligatorio");
        }
    }

    private void validarSeccionId(Long seccionId) {
        if (seccionId == null) {
            throw new IllegalArgumentException("El ID de la sección es obligatorio");
        }
    }

    private void validarCosto(Dinero costo) {
        if (costo == null) {
            throw new IllegalArgumentException("El costo es obligatorio");
        }
    }

    // Getters
    public Long getEstudianteId() {
        return estudianteId;
    }

    public Long getSeccionId() {
        return seccionId;
    }

    public LocalDate getFechaMatricula() {
        return fechaMatricula;
    }

    public EstadoMatricula getEstado() {
        return estado;
    }

    public Dinero getCosto() {
        return costo;
    }

    public List<Pago> getPagos() {
        return Collections.unmodifiableList(pagos);
    }

    public Optional<Calificacion> getCalificacion() {
        return Optional.ofNullable(calificacion);
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    // Enum para estado de matrícula
    public enum EstadoMatricula {
        PENDIENTE,
        PAGADO,
        ANULADO,
        COMPLETADO
    }
}

