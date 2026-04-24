package com.example.quiz.model;

import java.time.LocalDate;

public class MealEntry {
    private final LocalDate date;
    private final String mealType;
    private final String description;
    private final String diabetesType;

    public MealEntry(LocalDate date, String mealType, String description, String diabetesType) {
        this.date = date;
        this.mealType = mealType;
        this.description = description;
        this.diabetesType = diabetesType;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getMealType() {
        return mealType;
    }

    public String getDescription() {
        return description;
    }

    public String getDiabetesType() {
        return diabetesType;
    }
}
