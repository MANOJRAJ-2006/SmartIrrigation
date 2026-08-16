package com.smartirrigation;


public class IrrigationController {

    private boolean pumpOn = false;


    public String evaluate(SensorReading reading, boolean rainForecastAPI) {
        if (reading.isRainDetectedLocally() || rainForecastAPI) {
            boolean changed = pumpOn;
            pumpOn = false;
            return changed
                    ? "Rain present/forecast -> Pump turned OFF (water saved)."
                    : "Rain present/forecast -> Irrigation skipped (water saved).";
        }

        if (!pumpOn && reading.getSoilMoisturePercent() < Config.SOIL_DRY_THRESHOLD_PERCENT) {
            pumpOn = true;
            return "Soil is dry -> Pump turned ON.";
        }

        if (pumpOn && reading.getSoilMoisturePercent() > Config.SOIL_WET_THRESHOLD_PERCENT) {
            pumpOn = false;
            return "Soil moisture optimal -> Pump turned OFF.";
        }

        return "No change -> Pump is currently " + (pumpOn ? "ON" : "OFF") + ".";
    }

    public boolean isPumpOn() {
        return pumpOn;
    }
}
