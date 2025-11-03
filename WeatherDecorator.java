package com.example.weatherappj.logic;

import java.util.Random;

public class WeatherDecorator {
    private static final Random RANDOM = new Random();

    public static WeatherDetails decorateTemp(int temp) {
        String condition;
        if (temp < 0) {
            condition = "Snow";
        } else if (temp < 5) {
            condition = "Cold";
        } else if (temp < 15) {
            condition = "Cloudy";
        } else if (temp < 25) {
            condition = "Sunny";
        } else {
            condition = "Hot";
        }

        int humidity = 25 + RANDOM.nextInt(66); // 25..90
        int wind = 5 + RANDOM.nextInt(21); // 5..25
        int feels = temp + new int[]{-2, -1, 0, 1, 2}[RANDOM.nextInt(5)];

        return new WeatherDetails(temp, feels, humidity, wind, condition);
    }
}

