package org.softprimesolutions.cleanarquniversity.domain.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Clase base mejorada para todas las entidades de dominio
 *
 * Características:
 * - Auditing automático con Spring Data JPA
 * - Identidad basada en generics
 * - Equals/HashCode optimizado según DDD
 * - Serializable para cache distribuido
 * - Immutable fields para auditoría
 *
 * @param <ID> Tipo del identificador de la entidad
 *
 * @author Clean Architecture University
 * @version 2.0 - Optimizado para Java 21
 */
@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity<ID extends Serializable> implements Serializable {

    private static final long serialVersionUID = 1L;

    protected ID id;

    @CreatedDate
    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @LastModifiedDate
    @Column(name = "last_modified_date")
    private LocalDateTime lastModifiedDate;

    @CreatedBy
    @Column(name = "created_by", updatable = false, length = 100)
    private String createdBy;

    @LastModifiedBy
    @Column(name = "last_modified_by", length = 100)
    private String lastModifiedBy;

    @Column(name = "version")
    private Long version = 0L;

    protected BaseEntity() {
    }

    protected BaseEntity(ID id) {
        this.id = id;
    }

    /**
     * Equals basado en identidad de negocio (ID)
     * Siguiendo recomendaciones de DDD y Hibernate
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BaseEntity<?> that = (BaseEntity<?>) o;

        // Si ambos IDs son null, son diferentes instancias
        if (id == null && that.id == null) return false;

        return id != null && Objects.equals(id, that.id);
    }

    /**
     * HashCode consistente con equals
     * Usa constante para entidades transitorias (sin ID)
     */
    @Override
    public int hashCode() {
        return id != null ? Objects.hashCode(id) : 31;
    }

    /**
     * Indica si la entidad es nueva (no persistida)
     */
    public boolean isNew() {
        return id == null;
    }

    /**
     * Incrementa la versión para optimistic locking
     */
    public void incrementVersion() {
        this.version = this.version == null ? 1L : this.version + 1;
    }
}

