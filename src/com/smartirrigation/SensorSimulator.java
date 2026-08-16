package com.smartirrigation;

import java.util.Random;


public class SensorSimulator {

    private final Random random = new Random();

    private double soilMoisture = 45.0;
    private double temperature = 29.0;
    private double humidity = 55.0;

    
    public SensorReading nextReading(boolean pumpCurrentlyOn) {
        
        boolean rainDetected = random.nextDouble() < 0.15;

        if (rainDetected) {
            soilMoisture += 8 + random.nextDouble() * 6;
            humidity += 3 + random.nextDouble() * 4;
            temperature -= random.nextDouble() * 1.5;
        } else if (pumpCurrentlyOn) {
            soilMoisture += 6 + random.nextDouble() * 4;
        } else {
            soilMoisture -= 1.5 + random.nextDouble() * 2.0;
            temperature += (random.nextDouble() - 0.5) * 1.2;
            humidity += (random.nextDouble() - 0.5) * 3.0;
        }

        soilMoisture = clamp(soilMoisture, 0, 100);
        humidity = clamp(humidity, 10, 100);
        temperature = clamp(temperature, 15, 45);

        return new SensorReading(soilMoisture, temperature, humidity, rainDetected);
    }

    private double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
