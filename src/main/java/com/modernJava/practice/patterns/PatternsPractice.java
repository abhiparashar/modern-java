package com.modernJava.practice.patterns;

import java.util.List;

/**
 * PRACTICE: Pattern Matching
 * ===========================
 * Implement each method using switch pattern matching and/or instanceof patterns.
 * No traditional if-else chains — use switch expressions throughout.
 * Reference: src/main/java/com/modernJava/patterns/PatternMatchingExamples.java
 */
public class PatternsPractice {

    sealed interface Vehicle permits Car, Truck, Motorcycle, ElectricCar {}
    record Car(String model, int seats) implements Vehicle {}
    record Truck(String model, double payloadTons) implements Vehicle {}
    record Motorcycle(String model, boolean hasSidecar) implements Vehicle {}
    record ElectricCar(String model, int rangeKm) implements Vehicle {}

    // -------------------------------------------------------------------------
    // Exercise 1
    // Return a description string for each vehicle type:
    //   Car       → "model - sedan with N seats"
    //   Truck     → "model - truck carrying X tons"
    //   Motorcycle (with sidecar) → "model - motorcycle with sidecar"
    //   Motorcycle (no sidecar)   → "model - solo motorcycle"
    //   ElectricCar → "model - EV, range Nkm"
    // -------------------------------------------------------------------------
    static String describe(Vehicle v) {
        // TODO: use switch pattern matching
        return "";
    }

    // -------------------------------------------------------------------------
    // Exercise 2
    // Return the passenger capacity of each vehicle:
    //   Car → seats, Truck → 2, Motorcycle with sidecar → 2, Motorcycle → 1, ElectricCar → 5
    // -------------------------------------------------------------------------
    static int passengerCapacity(Vehicle v) {
        // TODO
        return 0;
    }

    // -------------------------------------------------------------------------
    // Exercise 3
    // Write a method that takes Object and returns a formatted string:
    //   Integer n where n < 0  → "negative: n"
    //   Integer n              → "positive: n"
    //   String s where blank   → "empty string"
    //   String s               → "string(N chars): s"
    //   List<?> l              → "list of N elements"
    //   null                   → "null"
    //   anything else          → "other: ClassName"
    // -------------------------------------------------------------------------
    static String inspect(Object obj) {
        // TODO
        return "";
    }

    // -------------------------------------------------------------------------
    // Exercise 4 (challenge) — nested deconstruction
    // Given a sealed hierarchy for JSON-like values:
    //   JsonNull, JsonBool, JsonNumber, JsonString, JsonArray
    // Write a pretty-printer that converts each to a string.
    // -------------------------------------------------------------------------
    sealed interface JsonValue permits JsonNull, JsonBool, JsonNumber, JsonString, JsonArray {}
    record JsonNull() implements JsonValue {}
    record JsonBool(boolean value) implements JsonValue {}
    record JsonNumber(double value) implements JsonValue {}
    record JsonString(String value) implements JsonValue {}
    record JsonArray(List<JsonValue> elements) implements JsonValue {}

    static String prettyPrint(JsonValue json) {
        // TODO: use switch deconstruction
        // JsonNull    → "null"
        // JsonBool    → "true" or "false"
        // JsonNumber  → the number (strip trailing .0 if whole number)
        // JsonString  → "\"value\""
        // JsonArray   → "[el1, el2, ...]" (recursively pretty-print elements)
        return "";
    }

    public static void main(String[] args) {
        List<Vehicle> fleet = List.of(
            new Car("Toyota Camry", 5),
            new Truck("Volvo FH", 20.5),
            new Motorcycle("Harley", true),
            new Motorcycle("Ducati", false),
            new ElectricCar("Tesla Model 3", 560)
        );

        System.out.println("=== Exercise 1: describe ===");
        fleet.forEach(v -> System.out.println(describe(v)));

        System.out.println("\n=== Exercise 2: capacity ===");
        fleet.forEach(v -> System.out.println(v.getClass().getSimpleName() + ": " + passengerCapacity(v)));

        System.out.println("\n=== Exercise 3: inspect ===");
        List<Object> objects = List.of(42, -7, "hello", "", "   ", List.of(1,2,3), 3.14);
        objects.forEach(o -> System.out.println(inspect(o)));
        System.out.println(inspect(null));

        System.out.println("\n=== Exercise 4: JSON pretty-print ===");
        JsonValue json = new JsonArray(List.of(
            new JsonNumber(1),
            new JsonString("hello"),
            new JsonBool(true),
            new JsonNull(),
            new JsonArray(List.of(new JsonNumber(2), new JsonNumber(3)))
        ));
        System.out.println(prettyPrint(json)); // [1, "hello", true, null, [2, 3]]
    }
}
