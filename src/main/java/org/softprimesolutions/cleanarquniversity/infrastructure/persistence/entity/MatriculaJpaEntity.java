package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad JPA para Matricula
 * Mapea a la tabla 'matricula' en la base de datos
 */
@Entity
@Table(name = "matricula")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatriculaJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "matricula_id")
    private Long id;

    @Column(name = "estudiante_id", nullable = false)
    private Long estudianteId;

    @Column(name = "seccion_id", nullable = false)
    private Long seccionId;

    @Column(name = "fecha_matricula", nullable = false)
    private LocalDate fechaMatricula;

    @Column(name = "estado", nullable = false, length = 20)
    private String estado;

    @Column(name = "costo", nullable = false, precision = 10, scale = 2)
    private BigDecimal costo;

    @Column(name = "moneda", length = 3)
    private String moneda;

    @Column(name = "metodo_pago", length = 50)
    private String metodoPago;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;


    @PrePersist
    protected void onCreate() {
        if (fechaRegistro == null) {
            fechaRegistro = LocalDateTime.now();
        }
        if (fechaMatricula == null) {
            fechaMatricula = LocalDate.now();
        }
        if (estado == null) {
            estado = "PENDIENTE";
        }
        if (moneda == null) {
            moneda = "PEN";
        }
    }
}

