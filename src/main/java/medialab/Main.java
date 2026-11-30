package medialab;

import com.google.gson.Gson;
import medialab.model.Island;
import medialab.model.Site;
import medialab.model.IslandUnit;

import java.io.FileReader;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        String path = "medialab/scenarios/b/island.json";
        Gson gson = new Gson();

        try (FileReader reader = new FileReader(path, StandardCharsets.UTF_8)) {
            Island island = gson.fromJson(reader, Island.class);

        System.out.printf("Island: %s (%dx%d) | Budget: %.2f EUR%n",
            island.getName(),
            island.getWidth(),
            island.getHeight(),
            island.getBudget());

        for(IslandUnit unit : island.getUnits()) {
            System.out.printf("- %s at (%d, %d) | Type: %s%n",
                unit.getId(), unit.getX(), unit.getY(), unit.getType());
        }

        for (Site site : island.getSites()) {
        System.out.printf("- %s at (%d, %d) | Allowed: %s%n",
            site.getId(), site.getX(), site.getY(), site.getAllowed());
}
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}