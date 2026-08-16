package com.smartirrigation;


public final class SensorReading {

    private final double soilMoisturePercent;
    private final double temperatureC;
    private final double humidityPercent;
    private final boolean rainDetectedLocally;

    public SensorReading(double soilMoisturePercent, double temperatureC,
                          double humidityPercent, boolean rainDetectedLocally) {
        this.soilMoisturePercent = soilMoisturePercent;
        this.temperatureC = temperatureC;
        this.humidityPercent = humidityPercent;
        this.rainDetectedLocally = rainDetectedLocally;
    }

    public double getSoilMoisturePercent() {
        return soilMoisturePercent;
    }

    public double getTemperatureC() {
        return temperatureC;
    }

    public double getHumidityPercent() {
        return humidityPercent;
    }

    public boolean isRainDetectedLocally() {
        return rainDetectedLocally;
    }

    @Override
    public String toString() {
        return String.format(
                "Soil: %5.1f%% | Temp: %5.1fC | Humidity: %5.1f%% | Local rain: %s",
                soilMoisturePercent, temperatureC, humidityPercent,
                rainDetectedLocally ? "YES" : "NO");
    }
}
