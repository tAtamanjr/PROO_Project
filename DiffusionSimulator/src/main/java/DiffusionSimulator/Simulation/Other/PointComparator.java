package DiffusionSimulator.Simulation.Other;

import java.util.Comparator;

import java.awt.Point;

public class PointComparator implements Comparator<Point> {
    public int compare(Point a, Point b) {
        return Integer.compare(a.x, b.x);
    }
}
