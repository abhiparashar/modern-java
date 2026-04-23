package com.modernJava.records;

import java.util.List;

/**
 * TOPIC: Record Deconstruction Patterns (Java 21)
 *
 * Pattern matching lets you destructure a record directly inside
 * instanceof checks and switch expressions — no manual accessor calls.
 */
public class RecordPatterns {

    sealed interface Shape permits Circle, Rectangle, Triangle {}
    record Circle(double radius) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height) implements Shape {}

    // Nested records for deep deconstruction
    record Address(String city, String country) {}
    record Person(String name, int age, Address address) {}

    // --- Area via switch deconstruction ---
    static double area(Shape shape) {
        return switch (shape) {
            case Circle(double r)          -> Math.PI * r * r;
            case Rectangle(double w, double h) -> w * h;
            case Triangle(double b, double h)  -> 0.5 * b * h;
        };
    }

    // --- Describe with guard patterns ---
    static String classify(Shape shape) {
        return switch (shape) {
            case Circle(double r) when r > 100  -> "huge circle (r=" + r + ")";
            case Circle(double r)               -> "circle (r=" + r + ")";
            case Rectangle(double w, double h) when w == h -> "square (" + w + ")";
            case Rectangle(double w, double h)  -> "rectangle (" + w + "x" + h + ")";
            case Triangle(double b, double h)   -> "triangle (b=" + b + ", h=" + h + ")";
        };
    }

    // --- Deep / nested deconstruction ---
    static String whereIsFrom(Object obj) {
        return switch (obj) {
            // Destructure Person AND nested Address in one pattern
            case Person(var name, var age, Address(var city, "USA"))
                -> name + " is from " + city + ", USA";
            case Person(var name, var age, Address(var city, var country))
                -> name + " is from " + city + ", " + country;
            default -> "unknown";
        };
    }

    // --- instanceof deconstruction ---
    static void printIfCircle(Shape shape) {
        if (shape instanceof Circle(double r) && r > 5) {
            System.out.println("Large circle with radius " + r);
        }
    }

    public static void main(String[] args) {
        List<Shape> shapes = List.of(
            new Circle(5),
            new Circle(150),
            new Rectangle(4, 4),
            new Rectangle(3, 7),
            new Triangle(6, 8)
        );

        shapes.forEach(s -> {
            System.out.printf("area=%-10.2f  %s%n", area(s), classify(s));
        });

        System.out.println();

        Person alice = new Person("Alice", 30, new Address("New York", "USA"));
        Person bob   = new Person("Bob",   25, new Address("London", "UK"));
        System.out.println(whereIsFrom(alice));
        System.out.println(whereIsFrom(bob));

        System.out.println();
        shapes.forEach(RecordPatterns::printIfCircle);
    }
}
