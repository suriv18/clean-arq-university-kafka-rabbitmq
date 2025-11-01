package org.softprimesolutions.cleanarquniversity.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad JPA para Seccion
 * Mapea a la tabla 'seccion' en la base de datos
 */
@Entity
@Table(name = "seccion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeccionJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seccion_id")
    private Long id;

    @Column(name = "curso_id", nullable = false)
    private Long cursoId;

    @Column(name = "profesor_id", nullable = false)
    private Long profesorId;

    @Column(name = "codigo", nullable = false, length = 20)
    private String codigo;

    @Column(name = "capacidad_maxima", nullable = false)
    private Integer capacidadMaxima;

    // Campo transient: NO existe en BD, se calcula consultando matrículas
    @Transient
    private Integer matriculados;

    @Column(name = "aula", length = 50)
    private String aula;

    @Column(name = "horario", length = 50)
    private String horario;

    @Column(name = "dias", length = 50)
    private String dias;

    @Column(name = "periodo_academico", nullable = false, length = 20)
    private String periodoAcademico;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;

    @Column(name = "activo")
    private Boolean activo;


    @PrePersist
    protected void onCreate() {
        if (fechaRegistro == null) {
            fechaRegistro = LocalDateTime.now();
        }
        if (activo == null) {
            activo = true;
        // matriculados es @Transient, se calcula dinámicamente
        }
    }
}

