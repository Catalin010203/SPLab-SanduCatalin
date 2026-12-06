package com.example.greennest.care.entity;

public enum CareActivityType {
    WATERING("Udare"),
    FERTILIZING("Fertilizare"),
    PRUNING("Tundere"),
    OTHER("Altă îngrijire");

    private final String displayName;
    CareActivityType(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
