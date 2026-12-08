package com.bucketobate.bookboard.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

import java.util.Objects;

@Entity
@Immutable
@Table(name = "languages")
public class Language {
    @Id
    @Column(name = "name", length = 20, updatable = false)
    private String name;

    protected Language() {}
    public Language(String name) { this.name = name; }

    public String getName() { return name; }

    @Override public boolean equals(Object o) {
        return o instanceof Language l && Objects.equals(getName(), l.getName());
    }
    @Override public int hashCode() { return Objects.hashCode(getName()); }
}
