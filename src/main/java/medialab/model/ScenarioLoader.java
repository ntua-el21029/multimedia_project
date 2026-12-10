package medialab.model;

import com.google.gson.Gson;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class ScenarioLoader {
    private final Gson gson = new Gson();

    private static class WeightsConfig {
        Map<String, Double> weights;
    }

    public ScenarioFinal load(Path scenarioDir) throws IOException {
        Island island;
        Catalog catalog;

        try (FileReader islandReader = new FileReader(scenarioDir.resolve("island.json").toFile(), StandardCharsets.UTF_8);  // opens connection to island.json which is in ssd
             FileReader catalogReader = new FileReader(scenarioDir.resolve("catalog.json").toFile(), StandardCharsets.UTF_8)) {  // opens connection to catalog.json
            island = gson.fromJson(islandReader, Island.class);
            catalog = gson.fromJson(catalogReader, Catalog.class);
        }

        List<DayTotal> days = loadDays(scenarioDir.resolve("days")); // loads the path to the days directory and applies loadDays method to it
        return new ScenarioFinal(island, catalog, days); // calls the constructor of ScenarioFinal
    }

    private List<DayTotal> loadDays(Path daysDir) throws IOException {  // define loadDays method
        List<DayTotal> dayTotals = new ArrayList<>(); // calls the constructor of ArrayList to create a new list 
        if (!Files.isDirectory(daysDir)) {
            return dayTotals;   // if not found, return empty list
        }

        Map<String, Double> weightsMap = loadWeights(daysDir.resolve("weights.json"));

        try (Stream<Path> files = Files.list(daysDir)) {  // opens a stream of paths to the files in the days directory
            List<Path> csvFiles = files
                    .filter(p -> p.toString().endsWith(".csv"))
                    .sorted(Comparator.comparing(p -> p.getFileName().toString())) // sorts the files by name
                    .toList();

            for (Path csvFile : csvFiles) {
                String fileName = csvFile.getFileName().toString();
                double weight = weightsMap.getOrDefault(fileName, 0.0);
                String profileName = fileName.replace(".csv", "");
                List<HourlyRecord> records = parseDayCsv(csvFile);

                dayTotals.add(new DayTotal(profileName, weight, records));
            }
        }
        return dayTotals;
    }

    private Map<String, Double> loadWeights(Path weightsFile) throws IOException {
        if (!Files.exists(weightsFile)) {
            return Collections.emptyMap();
        }
        try (FileReader reader = new FileReader(weightsFile.toFile(), StandardCharsets.UTF_8)) {
            WeightsConfig config = gson.fromJson(reader, WeightsConfig.class);
            return (config != null && config.weights != null) ? config.weights : Collections.emptyMap();
        }
    }

    private List<HourlyRecord> parseDayCsv(Path csvFile) throws IOException {
        List<String> lines = Files.readAllLines(csvFile, StandardCharsets.UTF_8);
        List<HourlyRecord> records = new ArrayList<>();
        if (lines.isEmpty()) {
            return records;
        }

        String[] headers = lines.get(0).trim().split(",");

        for (int row = 1; row < lines.size(); row++) {
            String line = lines.get(row).trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split(",");
            int hour = 0;
            double solar = 0.0;
            double windMs = 0.0;
            Map<String, Double> loads = new HashMap<>();

            for (int col = 0; col < headers.length && col < parts.length; col++) {
                String header = headers[col].trim();
                String value = parts[col].trim();
                switch (header) {
                    case "hour" -> hour = Integer.parseInt(value);
                    case "solar" -> solar = Double.parseDouble(value);
                    case "wind_ms" -> windMs = Double.parseDouble(value);
                    default -> loads.put(header, Double.parseDouble(value));
                }
            }
            records.add(new HourlyRecord(hour, solar, windMs, loads));
        }
        return records;
    }
}