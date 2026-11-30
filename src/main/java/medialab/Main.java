package medialab;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;

public class Main {
    static {
        System.setOut(new java.io.PrintStream(System.out, true, StandardCharsets.UTF_8));
    }
    public static void main(String[] args) {
        String path = "medialab/scenarios/a/island.json";
        try (FileReader reader = new FileReader(path, StandardCharsets.UTF_8)) {
            JsonObject island = JsonParser.parseReader(reader).getAsJsonObject();
            System.out.println("Island Name: " + island.get("name").getAsString());
            System.out.println("Budget: " + island.get("budget").getAsDouble() + " €");
        } catch (Exception e) {
            System.err.println("Parse error: " + e.getMessage());
        }
    }
}