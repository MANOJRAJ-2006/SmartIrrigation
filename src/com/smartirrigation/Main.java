package com.smartirrigation;

public class Main {

    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println(" SMART IRRIGATION SYSTEM USING IoT AND WEATHER DATA (Java Sim)");
        System.out.println("=================================================================");
        System.out.printf("Dry threshold: %.0f%% | Wet threshold: %.0f%% | Rain-skip probability: %.0f%%%n",
                Config.SOIL_DRY_THRESHOLD_PERCENT, Config.SOIL_WET_THRESHOLD_PERCENT,
                Config.RAIN_PROB_LIMIT_PERCENT);
        System.out.println();

        SensorSimulator sensors = new SensorSimulator();
        WeatherService weatherService = new WeatherService();
        IrrigationController controller = new IrrigationController();

        boolean rainForecast = false;

        for (int cycle = 1; cycle <= Config.SENSOR_CYCLES; cycle++) {
            if (cycle == 1 || cycle % Config.WEATHER_CHECK_EVERY_N == 0) {
                System.out.println("\n--- Checking weather forecast (cycle " + cycle + ") ---");
                rainForecast = weatherService.isRainLikelySoon();
            }

            SensorReading reading = sensors.nextReading(controller.isPumpOn());
            String decision = controller.evaluate(reading, rainForecast);
            System.out.printf("[Cycle %2d] %s | API rain forecast: %s%n",
                    cycle, reading, rainForecast ? "YES" : "NO");
            System.out.println("           Decision: " + decision);
            sleep(Config.CYCLE_DELAY_MS);
        }
        System.out.println("\n=================================================================");
        System.out.println(" Simulation complete. Final pump state: "
                + (controller.isPumpOn() ? "ON" : "OFF"));
        System.out.println("=================================================================");
    }
    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
