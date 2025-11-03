package com.example.weatherappj.logic;

import java.util.*;

public class WeatherStation {
    private final Map<String, CityForecast> data = new HashMap<>();

    public synchronized Map<String, CityForecast> getAll() {
        return new HashMap<>(data);
    }

    public synchronized void updateAll(Map<String, CityForecast> newData) {
        if (newData == null) return;
        data.putAll(newData);
    }

    public synchronized void addCities(List<String> cities) {
        if (cities == null) return;
        for (String city : cities) {
            if (!data.containsKey(city)) {
                WeatherDetails details = WeatherDecorator.decorateTemp(10 + new Random().nextInt(16)); // 10..25
                data.put(city, new CityForecast(city, details, Collections.emptyList()));
            }
        }
    }

    public synchronized Map<String, CityForecast> getAllForecasts() {
        return new HashMap<>(data);
    }
}

