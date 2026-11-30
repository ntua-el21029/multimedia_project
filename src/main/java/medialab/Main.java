package medialab;

import com.google.gson.Gson;
import medialab.model.Island;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        String path = "medialab/scenarios/a/island.json";
        Gson gson = new Gson();

        try (FileReader reader = new FileReader(path, StandardCharsets.UTF_8)) {
            Island island = gson.fromJson(reader, Island.class);

            System.out.println("Island: " + island.getName() + " (" + island.getWidth() + "x" + island.getHeight() + ")");
            System.out.println("Budget: " + island.getBudget());
            System.out.println("Units: " + island.getUnits());
            System.out.println("Sites: " + island.getSites());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}