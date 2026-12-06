package com.example.greennest.plant.dto;

import com.example.greennest.plant.entity.Plant;
import com.example.greennest.plant.entity.PlantHealthStatus;
import java.time.LocalDate;

public class PlantDto {
    private final Long id;
    private final String name;
    private final String species;
    private final String location;
    private final PlantHealthStatus healthStatus;
    private final LocalDate plantedOrPurchasedOn;
    private final String photoFilename;

    public PlantDto(Long id, String name, String species, String location,
                    PlantHealthStatus healthStatus, LocalDate plantedOrPurchasedOn,
                    String photoFilename) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.location = location;
        this.healthStatus = healthStatus;
        this.plantedOrPurchasedOn = plantedOrPurchasedOn;
        this.photoFilename = photoFilename;
    }

    public static PlantDto from(Plant plant) {
        return new PlantDto(plant.getId(), plant.getName(), plant.getSpecies(), plant.getLocation(),
                plant.getHealthStatus(), plant.getPlantedOrPurchasedOn(), plant.getPhotoFilename());
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public String getLocation() { return location; }
    public PlantHealthStatus getHealthStatus() { return healthStatus; }
    public LocalDate getPlantedOrPurchasedOn() { return plantedOrPurchasedOn; }
    public String getPhotoFilename() { return photoFilename; }
    public boolean hasPhoto() { return photoFilename != null && !photoFilename.isBlank(); }
}
