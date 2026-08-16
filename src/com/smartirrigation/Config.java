package com.smartirrigation;


public final class Config {

    public static final String WEATHER_API_KEY = "YOUR_OPENWEATHER_API_KEY";
    public static final String CITY_NAME = "Chennai,IN";
    public static final String FORECAST_URL =
            "https://api.openweathermap.org/data/2.5/forecast?q=%s&appid=%s&units=metric&cnt=4";

    public static final double SOIL_DRY_THRESHOLD_PERCENT = 30.0;
    public static final double SOIL_WET_THRESHOLD_PERCENT = 60.0;
    public static final double RAIN_PROB_LIMIT_PERCENT = 40.0;


    public static final int SENSOR_CYCLES = 15;
    public static final int WEATHER_CHECK_EVERY_N = 5;
    public static final long CYCLE_DELAY_MS = 700;

    private Config() {
    }
}
