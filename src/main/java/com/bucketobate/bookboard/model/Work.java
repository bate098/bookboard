package com.bucketobate.bookboard.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "works")
public class Work {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "works_seq")
    @SequenceGenerator(name = "works_seq_gen", sequenceName = "works_seq", allocationSize = 50)
    private Long id;

    @Column(nullable = false)
    private String title;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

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

    public Work(String title, Author author, GeoType geoType, WorkType workType,
                Difficulty difficulty, Language pubLanguage) {
        this.title = title;
        this.author = author;
        this.geoType = geoType;
        this.workType = workType;
        this.difficulty = difficulty;
        this.pubLanguage = pubLanguage;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
    public GeoType getGeoType() { return geoType; }
    public void setGeoType(GeoType geoType) { this.geoType = geoType; }
    public WorkType getWorkType() { return workType; }
    public void setWorkType(WorkType workType) { this.workType = workType; }
    public Difficulty getDifficultyLevel() { return difficulty; }
    public void setDifficultyLevel(Difficulty difficulty_level) {
        this.difficulty = difficulty_level;
    }
    public Language getPubLanguage() { return pubLanguage; }
    public void setPubLanguage(Language pubLanguage) { this.pubLanguage = pubLanguage; }
}
