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

    public CareActivityDto(Long id, CareActivityType type, LocalDateTime plannedAt,
                           LocalDateTime completedAt, String notes) {
        this.id = id;
        this.type = type;
        this.plannedAt = plannedAt;
        this.completedAt = completedAt;
        this.notes = notes;
    }

    public static CareActivityDto from(CareActivity activity) {
        return new CareActivityDto(activity.getId(), activity.getType(), activity.getPlannedAt(),
                activity.getCompletedAt(), activity.getNotes());
    }

    public Long getId() { return id; }
    public CareActivityType getType() { return type; }
    public String getTypeLabel() { return type.getDisplayName(); }
    public LocalDateTime getPlannedAt() { return plannedAt; }
    public String getPlannedAtLabel() { return plannedAt.format(FORMATTER); }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public String getCompletedAtLabel() { return completedAt == null ? "" : completedAt.format(FORMATTER); }
    public String getNotes() { return notes; }
    public boolean isOverdue() { return completedAt == null && plannedAt.isBefore(LocalDateTime.now()); }
}
