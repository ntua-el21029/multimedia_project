package medialab;

import com.google.gson.Gson;
import medialab.model.Catalog;
import medialab.model.CatalogItem;
import medialab.model.Island;
import medialab.model.IslandUnit;
import medialab.model.Site;

import java.io.FileReader;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        String scenario = "b";
        String islandPath = "medialab/scenarios/" + scenario + "/island.json";
        String catalogPath = "medialab/scenarios/" + scenario + "/catalog.json";
        Gson gson = new Gson();

        try (FileReader islandReader = new FileReader(islandPath, StandardCharsets.UTF_8);
             FileReader catalogReader = new FileReader(catalogPath, StandardCharsets.UTF_8)) {

            Island island = gson.fromJson(islandReader, Island.class);
            Catalog catalog = gson.fromJson(catalogReader, Catalog.class);

            System.out.printf("Island: %s (%dx%d) | Budget: %.2f EUR%n",
                    island.getName(),
                    island.getWidth(),
                    island.getHeight(),
                    island.getBudget());

            System.out.println("\n--- Units ---");
            for (IslandUnit unit : island.getUnits()) {
                System.out.printf("- %s at (%d, %d) | Type: %s%n",
                        unit.getId(), unit.getX(), unit.getY(), unit.getType());
            }

            System.out.println("\n--- Sites ---");
            for (Site site : island.getSites()) {
                System.out.printf("- %s at (%d, %d) | Allowed: %s%n",
                        site.getId(), site.getX(), site.getY(), site.getAllowed());
            }

            System.out.println("\n--- Catalog Items ---");
            for (CatalogItem item : catalog.getItems()) {
                System.out.printf("- %s [%s] | Size: %.0f | Capex: %.0f EUR%n",
                        item.getId(), item.getType(), item.getSize(), item.getCapex());
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}