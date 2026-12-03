package medialab.model;

import java.util.Collections;
import java.util.List;

public class DayTotal {
    private final String name;
    private final double weight;
    private final List<HourlyRecord> records;

    public DayTotal(String name, double weight, List<HourlyRecord> records) {
        this.name = name;
        this.weight = weight;
        this.records = Collections.unmodifiableList(records);
    }

    public String getName() { return name; }
    public double getWeight() { return weight; }
    public List<HourlyRecord> getRecords() { return records; }

    @Override
    public String toString() {
        return String.format("%s (weight: %.2f, hours: %d)", name, weight, records.size());
    }
}