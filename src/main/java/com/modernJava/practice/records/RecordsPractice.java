package com.modernJava.practice.records;

import java.util.List;

/**
 * PRACTICE: Records
 * ==================
 * Each exercise has a TODO. Read the description, implement it, then run main() to verify.
 * Reference: src/main/java/com/modernJava/records/
 */
public class RecordsPractice {

    // -------------------------------------------------------------------------
    // Exercise 1 — Basic record
    // Create a record `Book` with fields: title (String), author (String), year (int)
    // -------------------------------------------------------------------------
    // TODO: define record Book here


    // -------------------------------------------------------------------------
    // Exercise 2 — Compact constructor with validation
    // Create a record `Coordinate` with fields: lat (double), lon (double)
    // Validate: lat must be in [-90, 90], lon in [-180, 180]
    // -------------------------------------------------------------------------
    // TODO: define record Coordinate here


    // -------------------------------------------------------------------------
    // Exercise 3 — Custom method on a record
    // Create a record `Rectangle` with fields: width (double), height (double)
    // Add methods: area(), perimeter(), isSquare()
    // -------------------------------------------------------------------------
    // TODO: define record Rectangle here


    // -------------------------------------------------------------------------
    // Exercise 4 — Generic record
    // Create a generic record `Pair<A, B>` with fields: first (A), second (B)
    // Add a method swap() that returns Pair<B, A>
    // -------------------------------------------------------------------------
    // TODO: define record Pair here


    // -------------------------------------------------------------------------
    // Exercise 5 — Record implementing Comparable
    // Create a record `Student` with fields: name (String), gpa (double)
    // Implement Comparable so students sort by GPA descending (highest first)
    // -------------------------------------------------------------------------
    // TODO: define record Student here


    // -------------------------------------------------------------------------
    // Exercise 6 — Nested records + deconstruction
    // Create records: `Country(String name, String code)` and
    // `City(String name, Country country)`
    // Write a method: String describe(Object obj) using switch deconstruction
    // that returns "name is in country" for City and "unknown" for anything else.
    // -------------------------------------------------------------------------
    // TODO: define records Country and City here

    // TODO: implement static String describe(Object obj)


    public static void main(String[] args) {
        // --- Exercise 1 ---
        // Book b = new Book("Effective Java", "Bloch", 2018);
        // System.out.println(b);
        // System.out.println(b.title() + " by " + b.author());

        // --- Exercise 2 ---
        // Coordinate c = new Coordinate(51.5, -0.1);
        // System.out.println(c);
        // try { new Coordinate(200, 0); } catch (Exception e) { System.out.println("Caught: " + e.getMessage()); }

        // --- Exercise 3 ---
        // Rectangle r = new Rectangle(4, 6);
        // System.out.println("area=" + r.area() + " perimeter=" + r.perimeter() + " square=" + r.isSquare());
        // System.out.println(new Rectangle(5, 5).isSquare()); // true

        // --- Exercise 4 ---
        // Pair<String, Integer> p = new Pair<>("hello", 42);
        // System.out.println(p);
        // System.out.println(p.swap());

        // --- Exercise 5 ---
        // var students = List.of(new Student("Alice", 3.9), new Student("Bob", 3.5), new Student("Carol", 3.95));
        // students.stream().sorted().forEach(System.out::println);

        // --- Exercise 6 ---
        // City city = new City("Paris", new Country("France", "FR"));
        // System.out.println(describe(city));
        // System.out.println(describe("random"));

        System.out.println("Uncomment exercises as you complete them!");
    }
}
