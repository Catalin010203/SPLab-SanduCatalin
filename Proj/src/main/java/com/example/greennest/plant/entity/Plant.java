package com.example.greennest.plant.entity;

import com.example.greennest.garden.entity.Garden;
import com.example.greennest.care.entity.CareActivity;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "plants", indexes = @Index(name = "idx_plants_garden_id", columnList = "garden_id"))
public class Plant {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 100)
    private String species;

    @Column(nullable = false, length = 120)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PlantHealthStatus healthStatus;

    @Column(nullable = false)
    private LocalDate plantedOrPurchasedOn;

    @Column(length = 255)
    private String photoFilename;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "garden_id", nullable = false)
    private Garden garden;

    @OneToMany(mappedBy = "plant", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private java.util.List<CareActivity> careActivities = new java.util.ArrayList<>();

    protected Plant() {}

    public Plant(String name, String species, String location, PlantHealthStatus healthStatus,
                 LocalDate plantedOrPurchasedOn, String photoFilename, Garden garden) {
        this.name = name;
        this.species = species;
        this.location = location;
        this.healthStatus = healthStatus;
        this.plantedOrPurchasedOn = plantedOrPurchasedOn;
        this.photoFilename = photoFilename;
        this.garden = garden;
    }

    public void updateDetails(String name, String species, String location,
                              PlantHealthStatus healthStatus, LocalDate plantedOrPurchasedOn,
                              String photoFilename) {
        this.name = name;
        this.species = species;
        this.location = location;
        this.healthStatus = healthStatus;
        this.plantedOrPurchasedOn = plantedOrPurchasedOn;
        this.photoFilename = photoFilename;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public String getLocation() { return location; }
    public PlantHealthStatus getHealthStatus() { return healthStatus; }
    public LocalDate getPlantedOrPurchasedOn() { return plantedOrPurchasedOn; }
    public String getPhotoFilename() { return photoFilename; }
    public Garden getGarden() { return garden; }
}

