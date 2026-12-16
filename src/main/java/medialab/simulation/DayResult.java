package medialab.simulation;

import java.util.List;

public class DayResult {
    private final String dayName;
    private final double weight;
    private final List<HourlyResult> hourlySteps;
    private final double totalDemand;
    private final double totalDieselEnergy;
    private final double totalUnservedEnergy;
    private final double totalCurtailment;
    private final int dieselStartups;
    private final double totalEmissionsKg;
    private final double operatingCost;

    public DayResult(String dayName, double weight, List<HourlyResult> hourlySteps,
                               double totalDemand, double totalDieselEnergy, double totalUnservedEnergy,
                               double totalCurtailment, int dieselStartups, double totalEmissionsKg,
                               double operatingCost) {
        this.dayName = dayName;
        this.weight = weight;
        this.hourlySteps = hourlySteps;
        this.totalDemand = totalDemand;
        this.totalDieselEnergy = totalDieselEnergy;
        this.totalUnservedEnergy = totalUnservedEnergy;
        this.totalCurtailment = totalCurtailment;
        this.dieselStartups = dieselStartups;
        this.totalEmissionsKg = totalEmissionsKg;
        this.operatingCost = operatingCost;
    }

    public String getDayName() { return dayName; }
    public double getWeight() { return weight; }
    public List<HourlyResult> getHourlySteps() { return hourlySteps; }
    public double getTotalDemand() { return totalDemand; }
    public double getTotalDieselEnergy() { return totalDieselEnergy; }
    public double getTotalUnservedEnergy() { return totalUnservedEnergy; }
    public double getTotalCurtailment() { return totalCurtailment; }
    public int getDieselStartups() { return dieselStartups; }
    public double getTotalEmissionsKg() { return totalEmissionsKg; }
    public double getOperatingCost() { return operatingCost; }
}