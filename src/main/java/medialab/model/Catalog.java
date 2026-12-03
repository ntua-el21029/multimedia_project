package medialab.model;

import java.util.List;

public class Catalog {
    private List<CatalogItem> items;

    public List<CatalogItem> getItems() {
        return items;
    }

    public CatalogItem findById(String id) {
        if (items == null) return null;
        for (CatalogItem item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }
}