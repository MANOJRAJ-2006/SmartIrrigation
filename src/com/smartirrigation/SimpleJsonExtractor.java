package com.smartirrigation;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public final class SimpleJsonExtractor {

    private static final Pattern POP_PATTERN = Pattern.compile("\"pop\"\\s*:\\s*([0-9.]+)");
    private static final Pattern MAIN_PATTERN = Pattern.compile("\"main\"\\s*:\\s*\"([A-Za-z]+)\"");

    private SimpleJsonExtractor() {
    }

    
    public static List<Double> extractPopValues(String json) {
        List<Double> values = new ArrayList<>();
        Matcher m = POP_PATTERN.matcher(json);
        while (m.find()) {
            values.add(Double.parseDouble(m.group(1)));
        }
        return values;
    }

    public static List<String> extractWeatherMain(String json) {
        List<String> values = new ArrayList<>();
        Matcher m = MAIN_PATTERN.matcher(json);
        while (m.find()) {
            values.add(m.group(1));
        }
        return values;
    }
}
