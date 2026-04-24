package com.example.quiz.model;

import java.time.LocalDateTime;

public class GlucoseEntry {
    private final LocalDateTime timestamp;
    private final int valueMgDl;
    private final String note;
    private final String alertLevel;

    public GlucoseEntry(LocalDateTime timestamp, int valueMgDl, String note, String alertLevel) {
        this.timestamp = timestamp;
        this.valueMgDl = valueMgDl;
        this.note = note;
        this.alertLevel = alertLevel;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getValueMgDl() {
        return valueMgDl;
    }

    public String getNote() {
        return note;
    }

    public String getAlertLevel() {
        return alertLevel;
    }
}
