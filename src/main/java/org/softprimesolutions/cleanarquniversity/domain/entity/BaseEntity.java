package org.softprimesolutions.cleanarquniversity.domain.entity;

import java.util.Objects;

/**
 * Clase base para todas las entidades de dominio
 * Proporciona identidad y comportamiento común
 */
public abstract class BaseEntity<ID> {

    protected ID id;

    protected BaseEntity() {
    }

    protected BaseEntity(ID id) {
        this.id = id;
    }

    public ID getId() {
        return id;
    }

    public void setId(ID id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BaseEntity<?> that = (BaseEntity<?>) o;
        return id != null && Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

