package com.example.greennest.care.dto;

import com.example.greennest.care.entity.CareActivityType;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class CareActivityForm {
    @NotNull(message = "Alege tipul activității.")
    private CareActivityType type;

    @NotNull(message = "Alege data și ora.")
    @FutureOrPresent(message = "Data și ora trebuie să fie în prezent sau în viitor.")
    private LocalDateTime plannedAt;

    @Size(max = 500, message = "Notițele pot avea cel mult 500 de caractere.")
    private String notes;

    public CareActivityType getType() { return type; }
    public void setType(CareActivityType type) { this.type = type; }
    public LocalDateTime getPlannedAt() { return plannedAt; }
    public void setPlannedAt(LocalDateTime plannedAt) { this.plannedAt = plannedAt; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
