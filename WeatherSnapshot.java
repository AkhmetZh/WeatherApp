package com.example.weatherappj.logic;

import java.util.Map;

public class WeatherSnapshot {
    private final Map<String, CityForecast> citiesForecasts;
    private final String strategyName;

    public WeatherSnapshot(Map<String, CityForecast> citiesForecasts, String strategyName) {
        this.citiesForecasts = citiesForecasts;
        this.strategyName = strategyName;
    }

    public Map<String, CityForecast> getCitiesForecasts() {
        return citiesForecasts;
    }

    public String getStrategyName() {
        return strategyName;
    }
}

