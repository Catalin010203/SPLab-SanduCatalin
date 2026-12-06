package com.example.greennest.plant.dto;

import com.example.greennest.plant.entity.PlantHealthStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import org.springframework.web.multipart.MultipartFile;

public class PlantForm {
    @NotBlank(message = "Introdu numele plantei.")
    @Size(max = 100, message = "Numele poate avea cel mult 100 de caractere.")
    private String name;

    @NotBlank(message = "Introdu specia plantei.")
    @Size(max = 100, message = "Specia poate avea cel mult 100 de caractere.")
    private String species;

    @NotBlank(message = "Introdu locul plantei în grădină.")
    @Size(max = 120, message = "Locul poate avea cel mult 120 de caractere.")
    private String location;

    @NotNull(message = "Alege starea plantei.")
    private PlantHealthStatus healthStatus;

    @NotNull(message = "Alege data plantării sau cumpărării.")
    @PastOrPresent(message = "Data nu poate fi în viitor.")
    private LocalDate plantedOrPurchasedOn;

    private MultipartFile photo;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public PlantHealthStatus getHealthStatus() { return healthStatus; }
    public void setHealthStatus(PlantHealthStatus healthStatus) { this.healthStatus = healthStatus; }
    public LocalDate getPlantedOrPurchasedOn() { return plantedOrPurchasedOn; }
    public void setPlantedOrPurchasedOn(LocalDate plantedOrPurchasedOn) { this.plantedOrPurchasedOn = plantedOrPurchasedOn; }
    public MultipartFile getPhoto() { return photo; }
    public void setPhoto(MultipartFile photo) { this.photo = photo; }
}
