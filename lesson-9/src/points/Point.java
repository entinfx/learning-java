package points;

import java.util.Objects;

public class Point {
    private int x;
    private int y;
    private String label;

    public Point(int x, int y, String label) {
        this.x = x;
        this.y = y;
        this.label = label;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }

        Point point = (Point) object;

        return this.x == point.x && this.y == point.y && this.label.equals(point.label);
    }

    // ???
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
