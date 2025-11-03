package com.example.weatherappj.logic;


public class StrategyFactory {
    public static UpdateStrategy create(String type) {
        if (type == null) return new ManualStrategy();
        String t = type.toLowerCase();
        switch (t) {
            case "real_time":
            case "real-time":
            case "realtime":
                return new RealTimeStrategy();
            case "batch":
                return new BatchStrategy();
            case "manual":
            default:
                return new ManualStrategy();
        }
    }
}

