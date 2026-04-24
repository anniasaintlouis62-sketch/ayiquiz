package com.example.quiz.model;

import java.time.LocalDateTime;

public class TreatmentEntry {
    private final LocalDateTime timestamp;
    private final String treatmentName;
    private final String dose;
    private final String reminderTime;

    public TreatmentEntry(LocalDateTime timestamp, String treatmentName, String dose, String reminderTime) {
        this.timestamp = timestamp;
        this.treatmentName = treatmentName;
        this.dose = dose;
        this.reminderTime = reminderTime;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getTreatmentName() {
        return treatmentName;
    }

    public String getDose() {
        return dose;
    }

    public String getReminderTime() {
        return reminderTime;
    }
}
