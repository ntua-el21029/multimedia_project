package medialab.simulation;

public class HourlyResult {
    private final int hour;
    private final double demand;           // L(t)
    private final double pvGeneration;     // P_PV(t)
    private final double windGeneration;   // P_W(t)
    private final double dieselGeneration; // P_D(t)
    private final double batteryDischarge; // P_B^dis(t)
    private final double batteryCharge;    // P_B^ch(t)
    private final double unservedEnergy;   // U(t)
    private final double cutback;      // C(t)
    private final double batterySocKwh;    // Battery level at the end of the hour (kWh)

    public HourlyResult(int hour, double demand, double pvGeneration, double windGeneration,
                            double dieselGeneration, double batteryDischarge, double batteryCharge,
                            double unservedEnergy, double cutback, double batterySocKwh) {
        this.hour = hour;
        this.demand = demand;
        this.pvGeneration = pvGeneration;
        this.windGeneration = windGeneration;
        this.dieselGeneration = dieselGeneration;
        this.batteryDischarge = batteryDischarge;
        this.batteryCharge = batteryCharge;
        this.unservedEnergy = unservedEnergy;
        this.cutback = cutback;
        this.batterySocKwh = batterySocKwh;
    }

    public int getHour() { return hour; }
    public double getDemand() { return demand; }
    public double getPvGeneration() { return pvGeneration; }
    public double getWindGeneration() { return windGeneration; }
    public double getDieselGeneration() { return dieselGeneration; }
    public double getBatteryDischarge() { return batteryDischarge; }
    public double getBatteryCharge() { return batteryCharge; }
    public double getUnservedEnergy() { return unservedEnergy; }
    public double getCutback() { return cutback; }
    public double getBatterySocKwh() { return batterySocKwh; }
}