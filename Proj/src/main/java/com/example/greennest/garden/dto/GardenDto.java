package com.example.greennest.garden.dto;

import com.example.greennest.garden.entity.Garden;

public class GardenDto {
    private final Long id;
    private final String name;
    private final String location;
    private final String description;

    public GardenDto(Long id, String name, String location, String description) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
    }

    public static GardenDto from(Garden garden) {
        return new GardenDto(garden.getId(), garden.getName(), garden.getLocation(), garden.getDescription());
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
}
