package medialab.model;

import java.util.List;

public class ScenarioFinal {
    private final Island island;
    private final Catalog catalog;
    private final List<DayTotal> days;

    public ScenarioFinal(Island island, Catalog catalog, List<DayTotal> days) {
        this.island = island;
        this.catalog = catalog;
        this.days = days;
    }

    public Island getIsland() { return island; }
    public Catalog getCatalog() { return catalog; }
    public List<DayTotal> getDays() { return days; }
}