package medialab;

import medialab.model.ScenarioLoader;
import medialab.model.DayTotal;
import medialab.model.HourlyRecord;
import medialab.model.ScenarioFinal;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        ScenarioLoader loader = new ScenarioLoader();
        Path scenarioPath = Path.of("medialab/scenarios/b");

        try {
            ScenarioFinal scenario = loader.load(scenarioPath);

            System.out.println("Island: " + scenario.getIsland().getName());
            System.out.println("Units in the island: " + scenario.getIsland().getUnits().size());
            System.out.println("Types in the catalog: " + scenario.getCatalog().getItems().size());
            System.out.println("Simulation days: " + scenario.getDays().size());
            System.out.println("--------------------------------------------------");

            for (DayTotal day : scenario.getDays()) {
                System.out.printf("Day: %-10s | Weight: %5.1f | Hours: %d%n",
                        day.getName(), day.getWeight(), day.getRecords().size());
            }

            if (!scenario.getDays().isEmpty() && !scenario.getDays().get(0).getRecords().isEmpty()) {
                DayTotal firstDay = scenario.getDays().get(0);
                HourlyRecord firstHour = firstDay.getRecords().get(0);
                System.out.println("--------------------------------------------------");
                System.out.println("Sample (" + firstDay.getName() + ", hour " + firstHour.getHour() + "): "
                        + "solar=" + firstHour.getSolar()
                        + ", wind=" + firstHour.getWindMs()
                        + ", village=" + firstHour.getLoadFactor("village"));
            }

        } catch (IOException e) {
            System.err.println("Error loading the scenario: " + e.getMessage());
            e.printStackTrace();
        }
    }
}