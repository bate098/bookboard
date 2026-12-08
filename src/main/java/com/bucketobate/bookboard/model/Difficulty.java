package com.bucketobate.bookboard.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

import java.util.Objects;

@Entity
@Immutable
@Table(name = "difficulties")
public class Difficulty {

    @Id
    @Column(name = "name", length = 10, updatable = false)
    private String name;

    protected Difficulty() {}
    public Difficulty(String name) { this.name = name; }

    public String getName() { return name; }

    @Override public boolean equals(Object o) {
        return o instanceof Difficulty d && Objects.equals(getName(), d.getName());
    }
    @Override public int hashCode() { return Objects.hashCode(getName()); }
}
