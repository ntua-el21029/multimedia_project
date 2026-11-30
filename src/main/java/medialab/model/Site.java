package medialab.model;

import java.util.List;

public class Site {
    private String id;
    private int x;
    private int y;
    private List<String> allowed;

    public String getId() { return id; }
    public int getX() { return x; }
    public int getY() { return y; }
    public List<String> getAllowed() { return allowed; }

    @Override
    public String toString() {
        return id + " (" + x + "," + y + ") -> " + allowed;
    }
}