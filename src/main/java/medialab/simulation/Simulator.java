package medialab.simulation;

import medialab.model.CatalogItem;
import medialab.model.DayTotal;
import medialab.model.HourlyRecord;
import medialab.model.Island;
import medialab.model.IslandUnit;
import medialab.model.ScenarioFinal;
import medialab.model.Site;

import java.util.ArrayList;
import java.util.List;

public class Simulator {

    private double calculateInitialEnergy(double capacity, double socMin, double socMax) {
        double initialSoc = Math.min(Math.max(0.5, socMin), socMax);
        return initialSoc * capacity;
    }

    public void simulate(ScenarioFinal scenario, Placement placement) {
        Island island = scenario.getIsland();

        // Island units are only Diesel and Load    
        List<IslandUnit> diesels = new ArrayList<>(); // array for diesel units
        List<IslandUnit> loads = new ArrayList<>();  // array for load units

        for (IslandUnit unit : island.getUnits()) {
            if (unit.isDiesel()) {
                diesels.add(unit);
            } else if (unit.isLoad()) {
                loads.add(unit);
            }
        }

        // From Placement we have new items : PV, Wind, Battery
        double totalPvKw = 0.0;
        List<Site> windSites = new ArrayList<>();  // For wind we keep the site info because the power depends on the site info
        List<CatalogItem> batteries = new ArrayList<>(); // For battery we keep the item info

        for (Site site : island.getSites()) {
            CatalogItem item = placement.getAssignedItem(site.getId());
            if (item == null) {
                continue; // This site is empty (doesn't have  item)
            }

            if ("PV".equalsIgnoreCase(item.getType())) {
                totalPvKw += item.getSize();
            } else if ("WIND".equalsIgnoreCase(item.getType())) {
                windSites.add(site); 
            } else if ("BATTERY".equalsIgnoreCase(item.getType())) {
                batteries.add(item);
            }
        }

        double[] batteryEnergy = new double[batteries.size()];  // array with the current energy of each battery

        // Outer Loop for each day
        for (DayTotal day : scenario.getDays()) {

            // Day start : initialize the energy of each battery at 50% 
            for (int i = 0; i < batteries.size(); i++) {   // battery.size() is the length of batteries List
                CatalogItem b = batteries.get(i);
                batteryEnergy[i] = calculateInitialEnergy(b.getSize(), b.getSocMin(), b.getSocMax());
            }

            // Inner loop : 24 steps for each hour
            for (HourlyRecord record : day.getRecords()) {
                int hour = record.getHour();

                // P_L(t) calculation : total load demand for the hour
                double totalLoadDemand = 0.0;
                for (IslandUnit load : loads) {
                    totalLoadDemand += load.getScale() * record.getLoadFactor(load.getCategory()) * 1000.0;  
                }

                // P_PV(t) calculation : total PV power for the hour
                double pv = totalPvKw * record.getSolar();  

                // P_W(t) calculation : total windTurbine power for the hour
                double pw = 0.0;
                for (Site site : windSites) {
                    CatalogItem windTurbine = placement.getAssignedItem(site.getId());
                    double windSpeed = record.getWindMs();
                    if (isMountain(island, site.getX(), site.getY())) {
                        windSpeed *= 1.15;
                    }
                    pw += computeWindPower(windTurbine, windSpeed);  
                }
                

                // pleonasma N = L - (P_PV + P_W)
                double netLoad = totalLoadDemand - (pv + pw); 

                double batteryCharge = 0.0;
                double batteryDischarge = 0.0;
                double dieselEnergy = 0.0;
                double curtailment = 0.0;
                double unservedEnergy = 0.0;

                // Total Discharge calculation : D_max = min(pmax, max(0, BatteryEnergy - socMin * capacity)) for each battery
                double totalMaxDischarge = 0.0;
                for (int i = 0; i < batteries.size(); i++) {
                    CatalogItem b = batteries.get(i);
                    double minKwh = b.getSocMin() * b.getSize();
                    totalMaxDischarge += Math.min(b.getPmax(), Math.max(0.0, batteryEnergy[i] - minKwh));
                }





            }
        }
    }

    

    private boolean isMountain(Island island, int x, int y) {   // method to check if the site is mountain for the wind
        char cell = island.getMap().get(y).charAt(x);
        if (cell == '^') {
            return true;
        } else {
            return false;
        }
    }


   private double computeWindPower(CatalogItem windTurbine, double windSpeed) {
        if (windSpeed < windTurbine.getCutin() || windSpeed >= windTurbine.getCutout()) {
            return 0.0;
        }
        if (windSpeed >= windTurbine.getRated()) {
            return windTurbine.getSize();
        }
        double windSpeed3 = windSpeed * windSpeed * windSpeed;
        double cutin3 = windTurbine.getCutin() * windTurbine.getCutin() * windTurbine.getCutin();
        double rated3 = windTurbine.getRated() * windTurbine.getRated() * windTurbine.getRated();
        return windTurbine.getSize() * (windSpeed3 - cutin3) / (rated3 - cutin3);
    }


}