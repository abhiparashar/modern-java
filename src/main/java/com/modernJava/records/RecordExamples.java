package com.modernJava.records;

import java.util.Comparator;
import java.util.List;

// Records: immutable data carriers with auto-generated constructor, getters, equals, hashCode, toString
public class RecordExamples {

    record Point(double x, double y) {
        // Compact canonical constructor — validation
        Point {
            if (Double.isNaN(x) || Double.isNaN(y)) throw new IllegalArgumentException("NaN not allowed");
        }

        // Custom method on a record
        double distanceTo(Point other) {
            double dx = this.x - other.x;
            double dy = this.y - other.y;
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    record Range(int min, int max) {
        Range {
            if (min > max) throw new IllegalArgumentException("min > max");
        }
        int size() { return max - min; }
    }

    public static void main(String[] args) {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 4);
        System.out.println(p1);                        // Point[x=0.0, y=0.0]
        System.out.println(p1.distanceTo(p2));         // 5.0
        System.out.println(p1.equals(new Point(0, 0))); // true

        List<Point> points = List.of(new Point(3, 4), new Point(1, 1), new Point(5, 12));
        points.stream()
            .sorted(Comparator.comparingDouble(p -> p.distanceTo(new Point(0, 0))))
            .forEach(System.out::println);

        Range r = new Range(1, 10);
        System.out.println("Range size: " + r.size());
    }
}
