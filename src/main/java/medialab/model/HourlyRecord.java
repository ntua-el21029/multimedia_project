package medialab.model;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class HourlyRecord {
    private final int hour;
    private final double solar;
    private final double windMs;
    private final Map<String, Double> loadFactors; // for the last column

    public HourlyRecord(int hour, double solar, double windMs, Map<String, Double> loadFactors) {
        this.hour = hour;
        this.solar = solar;
        this.windMs = windMs;
        this.loadFactors = Collections.unmodifiableMap(new HashMap<>(loadFactors));
    }

    public int getHour() { return hour; }
    public double getSolar() { return solar; }
    public double getWindMs() { return windMs; }

    public double getLoadFactor(String category) {
        return loadFactors.getOrDefault(category, 0.0);
    }

    @Override
    public String toString() {
        return String.format("Hour %02d | Solar: %.3f | Wind: %.1f m/s | Loads: %s",
                hour, solar, windMs, loadFactors);
    }
}