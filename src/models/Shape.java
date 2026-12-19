package models;

import java.util.ArrayList;

public class Shape {
    // container of Points
    private ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    public ArrayList<Point> getPoints() {
        return points;
    }

    // Side i goes from point i to point i+1. The last side goes from the
    // last point back to the first one, which closes the shape.
    private double getSide(int i) {
        Point current = points.get(i);
        Point next = points.get((i + 1) % points.size());
        return current.distance(next);
    }

    // calculatePerimeter() - sum of all sides
    public double calculatePerimeter() {
        double perimeter = 0;
        for (int i = 0; i < points.size(); i++) {
            perimeter += getSide(i);
        }
        return perimeter;
    }

    // getAverageSide() - perimeter divided by number of sides
    public double getAverageSide() {
        if (points.isEmpty()) {
            return 0;
        }
        return calculatePerimeter() / points.size();
    }

    // getLongestSide()
    public double getLongest() {
        double longest = 0;
        for (int i = 0; i < points.size(); i++) {
            double side = getSide(i);
            if (side > longest) {
                longest = side;
            }
        }
        return longest;
    }
}
