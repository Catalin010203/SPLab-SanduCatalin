package com.example.greennest.garden.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class GardenForm {
    @NotBlank(message = "Introdu numele grădinii.")
    @Size(max = 100, message = "Numele poate avea cel mult 100 de caractere.")
    private String name;

    @NotBlank(message = "Introdu locația grădinii.")
    @Size(max = 120, message = "Locația poate avea cel mult 120 de caractere.")
    private String location;

    @Size(max = 500, message = "Descrierea poate avea cel mult 500 de caractere.")
    private String description;

    public GardenForm() {
    }

    public GardenForm(String name, String location, String description) {
        this.name = name;
        this.location = location;
        this.description = description;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
