package com.example.weatherappj.logic;

import java.util.List;

public class CityForecast {
    private final String city;
    private final WeatherDetails now;
    private final List<HourSlot> slots;

    public CityForecast(String city, WeatherDetails now, List<HourSlot> slots) {
        this.city = city;
        this.now = now;
        this.slots = slots;
    }

    public String getCity() {
        return city;
    }

    public WeatherDetails getNow() {
        return now;
    }

    public List<HourSlot> getSlots() {
        return slots;
    }
}
