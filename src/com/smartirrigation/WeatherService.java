package com.smartirrigation;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;


public class WeatherService {

    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(6))
            .build();


    public boolean isRainLikelySoon() {
        if (Config.WEATHER_API_KEY == null || Config.WEATHER_API_KEY.startsWith("YOUR_")) {
            System.out.println("[WeatherService] No API key configured - skipping live forecast check.");
            return false;
        }

        try {
            String url = String.format(Config.FORECAST_URL, Config.CITY_NAME, Config.WEATHER_API_KEY);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(8))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.out.println("[WeatherService] API returned HTTP " + response.statusCode()
                        + " - assuming no rain forecast.");
                return false;
            }

            String body = response.body();
            List<Double> popValues = SimpleJsonExtractor.extractPopValues(body);
            List<String> conditions = SimpleJsonExtractor.extractWeatherMain(body);

            for (Double pop : popValues) {
                if (pop * 100.0 >= Config.RAIN_PROB_LIMIT_PERCENT) {
                    System.out.printf("[WeatherService] Rain probability %.0f%% >= threshold -> rain likely.%n",
                            pop * 100.0);
                    return true;
                }
            }
            for (String condition : conditions) {
                if (condition.equalsIgnoreCase("Rain")) {
                    System.out.println("[WeatherService] Forecast condition 'Rain' found -> rain likely.");
                    return true;
                }
            }

            System.out.println("[WeatherService] No significant rain expected soon.");
            return false;

        } catch (Exception e) {
            System.out.println("[WeatherService] Could not reach weather API (" + e.getClass().getSimpleName()
                    + ") - assuming no rain forecast.");
            return false;
        }
    }
}
