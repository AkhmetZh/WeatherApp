package com.example.weatherappj.logic;

import java.util.*;
import java.util.concurrent.*;

public class WeatherFacade {
    private final WeatherStation station = new WeatherStation();
    private final Set<WeatherObserver> observers = Collections.synchronizedSet(new HashSet<WeatherObserver>());
    private UpdateStrategy strategy = new BatchStrategy();
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private ScheduledFuture<?> scheduledFuture;
    private final ExecutorService worker = Executors.newSingleThreadExecutor();

    private final long autoUpdateIntervalSeconds = 8L;

    public WeatherFacade() {
    }

    public void initializeDefaultCities() {
        List<String> cities = Arrays.asList("Astana", "Almaty", "Tokyo", "London", "New York");
        station.addCities(cities);
        manualRefresh();
    }

    public boolean addObserver(WeatherObserver observer) {
        return observers.add(observer);
    }

    public boolean removeObserver(WeatherObserver observer) {
        return observers.remove(observer);
    }

    public String currentStrategyName() {
        return strategy != null ? strategy.getName() : "Unknown";
    }

    public WeatherSnapshot snapshot() {
        return new WeatherSnapshot(station.getAllForecasts(), currentStrategyName());
    }

    public synchronized void setStrategy(UpdateStrategy newStrategy) {
        if (newStrategy == null) return;
        this.strategy = newStrategy;
        stopAutoUpdates();
        startAutoUpdates();
        notifyObservers();
    }

    public void manualRefresh() {
        worker.submit(() -> {
            try {
                List<String> cities = new ArrayList<>(station.getAll().keySet());
                Map<String, CityForecast> updated = strategy.fetchNow(cities);
                station.updateAll(updated);
                notifyObservers();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private synchronized void startAutoUpdates() {
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) return;
        scheduledFuture = scheduler.scheduleAtFixedRate(this::manualRefresh, autoUpdateIntervalSeconds, autoUpdateIntervalSeconds, TimeUnit.SECONDS);
    }

    private synchronized void stopAutoUpdates() {
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            scheduledFuture = null;
        }
    }

    private void notifyObservers() {
        Map<String, CityForecast> snap = station.getAll();
        List<WeatherObserver> copy;
        synchronized (observers) {
            copy = new ArrayList<>(observers);
        }
        for (WeatherObserver o : copy) {
            try {
                o.onWeatherUpdated(snap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void shutdown() {
        stopAutoUpdates();
        scheduler.shutdownNow();
        worker.shutdownNow();
    }
}

