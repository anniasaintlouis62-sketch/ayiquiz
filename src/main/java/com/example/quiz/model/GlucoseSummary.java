package com.example.quiz.model;

public class GlucoseSummary {
    private final int min;
    private final int max;
    private final double average;
    private final String trend;

    public GlucoseSummary(int min, int max, double average, String trend) {
        this.min = min;
        this.max = max;
        this.average = average;
        this.trend = trend;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    public double getAverage() {
        return average;
    }

    public String getTrend() {
        return trend;
    }
}
