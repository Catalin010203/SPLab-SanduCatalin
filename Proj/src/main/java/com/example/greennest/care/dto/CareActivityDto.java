package com.example.greennest.care.dto;

import com.example.greennest.care.entity.CareActivity;
import com.example.greennest.care.entity.CareActivityType;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CareActivityDto {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy 'la' HH:mm");
    private final Long id;
    private final CareActivityType type;
    private final LocalDateTime plannedAt;
    private final LocalDateTime completedAt;
    private final String notes;
    private final Long plantId;
    private final String plantName;
    private final Long gardenId;
    private final String gardenName;

    public CareActivityDto(Long id, CareActivityType type, LocalDateTime plannedAt,
                           LocalDateTime completedAt, String notes, Long plantId,
                           String plantName, Long gardenId, String gardenName) {
        this.id = id;
        this.type = type;
        this.plannedAt = plannedAt;
        this.completedAt = completedAt;
        this.notes = notes;
        this.plantId = plantId;
        this.plantName = plantName;
        this.gardenId = gardenId;
        this.gardenName = gardenName;
    }

    public static CareActivityDto from(CareActivity activity) {
        return new CareActivityDto(activity.getId(), activity.getType(), activity.getPlannedAt(),
                activity.getCompletedAt(), activity.getNotes(), activity.getPlant().getId(),
                activity.getPlant().getName(), activity.getPlant().getGarden().getId(),
                activity.getPlant().getGarden().getName());
    }

    public Long getId() { return id; }
    public CareActivityType getType() { return type; }
    public String getTypeLabel() { return type.getDisplayName(); }
    public LocalDateTime getPlannedAt() { return plannedAt; }
    public String getPlannedAtLabel() { return plannedAt.format(FORMATTER); }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public String getCompletedAtLabel() { return completedAt == null ? "" : completedAt.format(FORMATTER); }
    public String getNotes() { return notes; }
    public Long getPlantId() { return plantId; }
    public String getPlantName() { return plantName; }
    public Long getGardenId() { return gardenId; }
    public String getGardenName() { return gardenName; }
    public boolean isOverdue() { return completedAt == null && plannedAt.isBefore(LocalDateTime.now()); }
}
