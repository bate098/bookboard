package com.bucketobate.bookboard.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "works")
public class Work {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "works_seq_gen")
    @SequenceGenerator(name = "works_seq_gen", sequenceName = "works_seq", allocationSize = 50)
    private Long id;

    @Column(nullable = false)
    private String title;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "work_authors",
            joinColumns = @JoinColumn(name = "work_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id"))
    @OrderColumn(name = "author_order")
    private List<Author> authors = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "geo_type", nullable = false)
    private GeoType geoType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "work_type", nullable = false)
    private WorkType workType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "difficulty", nullable = false)
    private Difficulty difficulty;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pub_language", nullable = false)
    private Language pubLanguage;

    protected Work() {} //constructor required by JPA?

    public Work(String title, List<Author> authors, GeoType geoType, WorkType workType,
                Difficulty difficulty, Language pubLanguage) {
        this.title = title;
        setAuthors(authors);
        this.geoType = geoType;
        this.workType = workType;
        this.difficulty = difficulty;
        this.pubLanguage = pubLanguage;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public List<Author> getAuthors() { return Collections.unmodifiableList(authors); }
    public void setAuthors(List<Author> authors) {
        if (authors == null || authors.isEmpty()) {
            throw new IllegalArgumentException("A work needs at least one author");
        }
        // Mutate the managed list rather than replacing it, so Hibernate keeps tracking it
        this.authors.clear();
        this.authors.addAll(authors);
    }
    public GeoType getGeoType() { return geoType; }
    public void setGeoType(GeoType geoType) { this.geoType = geoType; }
    public WorkType getWorkType() { return workType; }
    public void setWorkType(WorkType workType) { this.workType = workType; }
    public Difficulty getDifficulty() { return difficulty; }
    public void setDifficulty(Difficulty difficulty_level) {
        this.difficulty = difficulty_level;
    }
    public Language getPubLanguage() { return pubLanguage; }
    public void setPubLanguage(Language pubLanguage) { this.pubLanguage = pubLanguage; }
}
