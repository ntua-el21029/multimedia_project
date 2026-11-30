package medialab.model;

import java.util.List;

public class Island {
    private String name;
    private int width;
    private int height;
    private double budget;
    private List<String> map;
    private List<IslandUnit> units;
    private List<Site> sites;

    public String getName() { return name; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public double getBudget() { return budget; }
    public List<String> getMap() { return map; }
    public List<IslandUnit> getUnits() { return units; }
    public List<Site> getSites() { return sites; }
}