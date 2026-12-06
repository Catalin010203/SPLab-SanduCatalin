package com.example.greennest.plant.entity;

public enum PlantHealthStatus {
    HEALTHY("Sănătoasă"),
    NEEDS_ATTENTION("Necesită atenție"),
    RECOVERING("În recuperare");

    private final String displayName;
    PlantHealthStatus(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
