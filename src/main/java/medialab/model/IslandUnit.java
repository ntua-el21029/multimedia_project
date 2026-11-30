package medialab.model;

public class IslandUnit {
    private String id;
    private String type;
    private int x;
    private int y;

    //DIESEL
    private double pmin;
    private double pmax;
    private double fuel;
    private double co2;
    private double start;

    //LOAD
    private String category;
    private double scale;

    public String getId() { return id; }
    public String getType() { return type; }
    public int getX() { return x; }
    public int getY() { return y; }

    public double getPmin() { return pmin; }
    public double getPmax() { return pmax; }
    public double getFuel() { return fuel; }
    public double getCo2() { return co2; }
    public double getStart() { return start; }

    public String getCategory() { return category; }
    public double getScale() { return scale; }

    public boolean isDiesel() { return "DIESEL".equalsIgnoreCase(type); }
    public boolean isLoad() { return "LOAD".equalsIgnoreCase(type); }

    @Override
    public String toString() {
        return id + " [" + type + "] (" + x + "," + y + ")";
    }
}