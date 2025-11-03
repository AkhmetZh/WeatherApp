package com.example.weatherappj.logic;

public class WeatherDetails {
    private final int temperature;
    private final int feelsLike;
    private final int humidity;
    private final int windKph;
    private final String condition;

    public WeatherDetails(int temperature, int feelsLike, int humidity, int windKph, String condition) {
        this.temperature = temperature;
        this.feelsLike = feelsLike;
        this.humidity = humidity;
        this.windKph = windKph;
        this.condition = condition;
    }

    public int getTemperature() {
        return temperature;
    }

    public int getFeelsLike() {
        return feelsLike;
    }

    public int getHumidity() {
        return humidity;
    }

    public int getWindKph() {
        return windKph;
    }

    public String getCondition() {
        return condition;
    }
}

