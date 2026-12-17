package medialab.simulation;

import java.util.List;

public class SimulationResult {
    private final Placement placement;
    private final List<DayResult> dayResults;
    private final double totalInvestment;
    private final double annualizedInvestment;
    private final double annualOperatingCost;
    private final double totalAnnualCost; // K
    private final double annualEmissionsKg;
    private final double totalUnservedEnergy;
    private final double totalCutback;
    private final double resShare;        
    private final boolean feasible;       

    public SimulationResult(Placement placement, List<DayResult> dayResults, double totalInvestment,
                            double annualizedInvestment, double annualOperatingCost, double totalAnnualCost,
                            double annualEmissionsKg, double totalUnservedEnergy, double totalCutback,
                            double resShare, boolean feasible) {
        this.placement = placement;
        this.dayResults = dayResults;
        this.totalInvestment = totalInvestment;
        this.annualizedInvestment = annualizedInvestment;
        this.annualOperatingCost = annualOperatingCost;
        this.totalAnnualCost = totalAnnualCost;
        this.annualEmissionsKg = annualEmissionsKg;
        this.totalUnservedEnergy = totalUnservedEnergy;
        this.totalCutback = totalCutback;
        this.resShare = resShare;
        this.feasible = feasible;
    }

    public Placement getPlacement() { return placement; }
    public List<DayResult> getDayResults() { return dayResults; }
    public double getTotalInvestment() { return totalInvestment; }
    public double getAnnualizedInvestment() { return annualizedInvestment; }
    public double getAnnualOperatingCost() { return annualOperatingCost; }
    public double getTotalAnnualCost() { return totalAnnualCost; }
    public double getAnnualEmissionsKg() { return annualEmissionsKg; }
    public double getTotalUnservedEnergy() { return totalUnservedEnergy; }
    public double getTotalCutback() { return totalCutback; }
    public double getResShare() { return resShare; }
    public boolean isFeasible() { return feasible; }
}