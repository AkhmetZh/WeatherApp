package com.example.weatherappj.logic;


public class HourSlot {
    private final int hour;
    private final String label;
    private final int temperature;

    public HourSlot(int hour, String label, int temperature) {
        this.hour = hour;
        this.label = label;
        this.temperature = temperature;
    }

    public int getHour() {
        return hour;
    }

    public String getLabel() {
        return label;
    }

    public int getTemperature() {
        return temperature;
    }
}

