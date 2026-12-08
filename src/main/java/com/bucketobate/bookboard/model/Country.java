package com.bucketobate.bookboard.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@Table(name = "countries")
public class Country {
    @Id
    private Long id;

    private String name;

    @Column(name = "iso_code")
    private String isoCode;

    protected Country() {}

    public Country(String name, String isoCode) {
        this.name = name;
        this.isoCode = isoCode;
    }

    public String getName() { return name; }

    public String getIsoCode() { return isoCode; }
}
