package medialab.simulation;

import medialab.model.CatalogItem;
import medialab.model.Site;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Placement {
    private final Map<String, CatalogItem> assignments = new LinkedHashMap<>();

    public void assign(Site site, CatalogItem item) {
        if (item == null) {
            assignments.remove(site.getId());
            return;
        }
        if (site.getAllowed() != null && !site.getAllowed().contains(item.getType())) {
            throw new IllegalArgumentException(
                    "This type of item " + item.getType() + " is not allowed in this site " + site.getId());
        }
        assignments.put(site.getId(), item);
    }

    public CatalogItem getAssignedItem(String siteId) {
        return assignments.get(siteId);
    }

    public Map<String, CatalogItem> getAssignments() {
        return Collections.unmodifiableMap(assignments);
    }

    public double getTotalInvestment() {
        double sum = 0.0;
        for (CatalogItem item : assignments.values()) {
            sum += item.getCapex();
        }
        return sum;
    }

    public double getAnnualizedInvestment() {
        double sum = 0.0;
        for (CatalogItem item : assignments.values()) {
            sum += item.getCapex() / item.getLife();
        }
        return sum;
    }
}