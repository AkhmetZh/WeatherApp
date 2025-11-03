package com.example.weatherappj.logic;

import java.util.Map;

public interface WeatherObserver {
    void onWeatherUpdated(Map<String, CityForecast> all);
}

