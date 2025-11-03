package com.example.weatherappj.logic;

import java.util.*;
import java.util.stream.Collectors;

public interface UpdateStrategy {
    String getName();
    Map<String, CityForecast> fetchNow(List<String> cities);
}

class RealTimeStrategy implements UpdateStrategy {
    private final String name = "Real-Time";
    private final List<Integer> hours = Arrays.asList(0,3,6,9,12,15,18,21);
    private final Random rand = new Random();

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Map<String, CityForecast> fetchNow(List<String> cities) {
        Map<String, CityForecast> result = new HashMap<>();
        for (String city : cities) {
            int base = cityDefaultBase(city);
            List<HourSlot> slots = hours.stream()
                    .map(h -> {
                        int temp = base + rand.nextInt(7) - 3 + hourBias(h);
                        return new HourSlot(h, String.format("%02dh", h), temp);
                    })
                    .collect(Collectors.toList());
            int nowTemp = slots.get(3).getTemperature(); // index 3 -> 9h slot to mimic original
            WeatherDetails details = WeatherDecorator.decorateTemp(nowTemp);
            result.put(city, new CityForecast(city, details, slots));
        }
        return result;
    }

    private int cityDefaultBase(String city) {
        if (city == null) return 16;
        switch (city.toLowerCase()) {
            case "astana":
            case "nur-sultan":
                return 12;
            case "almaty":
                return 15;
            case "tokyo":
                return 20;
            case "beijing":
                return 18;
            case "london":
                return 13;
            case "new york":
                return 15;
            case "seoul":
                return 19;
            case "paris":
                return 14;
            case "moscow":
                return 9;
            case "berlin":
                return 13;
            case "sydney":
                return 22;
            case "dubai":
                return 30;
            case "istanbul":
                return 17;
            case "madrid":
                return 21;
            case "rome":
                return 20;
            default:
                return 16;
        }
    }

    private int hourBias(int hour) {
        switch (hour) {
            case 0: return -2;
            case 3: return -3;
            case 6: return -1;
            case 9: return 1;
            case 12: return 3;
            case 15: return 2;
            case 18: return 0;
            case 21: return -1;
            default: return 0;
        }
    }
}

class BatchStrategy implements UpdateStrategy {
    private final String name = "Batch";
    private final List<Integer> hours = Arrays.asList(0,3,6,9,12,15,18,21);
    private final Random rand = new Random();

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Map<String, CityForecast> fetchNow(List<String> cities) {
        Map<String, CityForecast> result = new HashMap<>();
        for (String city : cities) {
            int base = 10 + rand.nextInt(16); // 10..25
            List<HourSlot> slots = hours.stream()
                    .map(h -> {
                        int temp = base - 3 + rand.nextInt(8); // base-3 .. base+4
                        return new HourSlot(h, String.format("%02dh", h), temp);
                    })
                    .collect(Collectors.toList());
            int nowTemp = slots.get(3).getTemperature();
            WeatherDetails details = WeatherDecorator.decorateTemp(nowTemp);
            result.put(city, new CityForecast(city, details, slots));
        }
        return result;
    }
}

class ManualStrategy implements UpdateStrategy {
    private final String name = "Manual";
    private final List<Integer> hours = Arrays.asList(0,3,6,9,12,15,18,21);
    private final Random rand = new Random();

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Map<String, CityForecast> fetchNow(List<String> cities) {
        Map<String, CityForecast> result = new HashMap<>();
        for (String city : cities) {
            int base = 8 + rand.nextInt(15); // 8..22
            List<HourSlot> slots = hours.stream()
                    .map(h -> {
                        int temp = base - 4 + rand.nextInt(9); // base-4 .. base+4
                        return new HourSlot(h, String.format("%02dh", h), temp);
                    })
                    .collect(Collectors.toList());
            int nowTemp = slots.get(3).getTemperature();
            WeatherDetails details = WeatherDecorator.decorateTemp(nowTemp);
            result.put(city, new CityForecast(city, details, slots));
        }
        return result;
    }
}

