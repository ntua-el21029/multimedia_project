package medialab.model;

import com.google.gson.annotations.SerializedName;

public class CatalogItem {
    private String id;
    private String type;
    private double size;
    private double capex;
    private int life;

    // exclusive for WIND
    private double cutin;
    private double rated;
    private double cutout;

    // exclusive for BATTERY
    private double pmax;
    private double eff;
    @SerializedName("soc_min")
    private double socMin;
    @SerializedName("soc_max")
    private double socMax;

    public String getId() { return id; }
    public String getType() { return type; }
    public double getSize() { return size; }
    public double getCapex() { return capex; }
    public int getLife() { return life; }

    public double getCutin() { return cutin; }
    public double getRated() { return rated; }
    public double getCutout() { return cutout; }

    public double getPmax() { return pmax; }
    public double getEff() { return eff; }
    public double getSocMin() { return socMin; }
    public double getSocMax() { return socMax; }

    @Override
    public String toString() {
        return String.format("%s [%s] | Size: %.0f | Cost: %.0f EUR | Life: %d yrs",
                id, type, size, capex, life);
    }
}