package com.example.quiz.model;

import java.time.LocalDate;

public class ActivityEntry {
    private final LocalDate date;
    private final String activity;
    private final int durationMinutes;
    private final String advice;

    public ActivityEntry(LocalDate date, String activity, int durationMinutes, String advice) {
        this.date = date;
        this.activity = activity;
        this.durationMinutes = durationMinutes;
        this.advice = advice;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getActivity() {
        return activity;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getAdvice() {
        return advice;
    }
}
