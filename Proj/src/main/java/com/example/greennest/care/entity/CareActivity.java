package com.example.greennest.care.entity;

import com.example.greennest.plant.entity.Plant;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "care_activities", indexes = {
        @Index(name = "idx_care_plant_scheduled", columnList = "plant_id, planned_at"),
        @Index(name = "idx_care_completed_at", columnList = "completed_at")
})
public class CareActivity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private CareActivityType type;

    @Column(name = "planned_at", nullable = false)
    private LocalDateTime plannedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(length = 500)
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "plant_id", nullable = false)
    private Plant plant;

    protected CareActivity() {}

    public CareActivity(CareActivityType type, LocalDateTime plannedAt, String notes, Plant plant) {
        this.type = type;
        this.plannedAt = plannedAt;
        this.notes = notes;
        this.plant = plant;
    }

    public void updateDetails(CareActivityType type, LocalDateTime plannedAt, String notes) {
        this.type = type;
        this.plannedAt = plannedAt;
        this.notes = notes;
    }

    public void markCompleted(LocalDateTime completedAt) {
        if (this.completedAt == null) this.completedAt = completedAt;
    }

    public Long getId() { return id; }
    public CareActivityType getType() { return type; }
    public LocalDateTime getPlannedAt() { return plannedAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public boolean isCompleted() { return completedAt != null; }
    public String getNotes() { return notes; }
    public Plant getPlant() { return plant; }
}

