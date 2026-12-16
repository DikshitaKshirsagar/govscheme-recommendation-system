package com.govscheme.scheme.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "schemes")
public class Scheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "description", nullable = false, length = 4000)
    private String description;

    @Column(name = "category", nullable = false, length = 50)
    private String category;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private SchemeStatus status = SchemeStatus.DRAFT;

    @Column(name = "source", length = 255)
    private String source;

    @Column(name = "last_verified_date")
    private LocalDate lastVerifiedDate;

    @Column(name = "official_link", length = 500)
    private String officialLink;

    @Column(name = "application_deadline")
    private LocalDate applicationDeadline;

    // Sets (not Lists) so that all three can be loaded together in one query
    @OneToMany(mappedBy = "scheme")
    private Set<SchemeBenefit> benefits = new LinkedHashSet<>();

    @OneToMany(mappedBy = "scheme")
    private Set<SchemeDocument> documents = new LinkedHashSet<>();

    @OneToMany(mappedBy = "scheme")
    private Set<SchemeLocation> locations = new LinkedHashSet<>();

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public SchemeStatus getStatus() {
        return status;
    }

    public void setStatus(SchemeStatus status) {
        this.status = status;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public LocalDate getLastVerifiedDate() {
        return lastVerifiedDate;
    }

    public void setLastVerifiedDate(LocalDate lastVerifiedDate) {
        this.lastVerifiedDate = lastVerifiedDate;
    }

    public String getOfficialLink() {
        return officialLink;
    }

    public void setOfficialLink(String officialLink) {
        this.officialLink = officialLink;
    }

    public LocalDate getApplicationDeadline() {
        return applicationDeadline;
    }

    public void setApplicationDeadline(LocalDate applicationDeadline) {
        this.applicationDeadline = applicationDeadline;
    }

    public Set<SchemeBenefit> getBenefits() {
        return benefits;
    }

    public Set<SchemeDocument> getDocuments() {
        return documents;
    }

    public Set<SchemeLocation> getLocations() {
        return locations;
    }
}