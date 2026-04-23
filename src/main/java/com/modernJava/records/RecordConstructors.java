package com.modernJava.records;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * TOPIC: Record Constructors — three kinds
 *
 * 1. Canonical constructor  — matches all components, auto-generated if omitted
 * 2. Compact constructor    — no parameter list; components assigned after body runs
 * 3. Custom constructor     — must delegate to canonical via this(...)
 */
public class RecordConstructors {

    // --- 1. Explicit canonical constructor ---
    record Temperature(double value, String unit) {
        // Explicit canonical: same params as components, you handle assignment yourself
        Temperature(double value, String unit) {
            this.value = Math.round(value * 10.0) / 10.0; // round to 1 decimal
            this.unit = Objects.requireNonNull(unit, "unit must not be null").toUpperCase();
        }

        Temperature toCelsius() {
            return switch (unit) {
                case "C"  -> this;
                case "F"  -> new Temperature((value - 32) * 5.0 / 9.0, "C");
                case "K"  -> new Temperature(value - 273.15, "C");
                default   -> throw new IllegalArgumentException("Unknown unit: " + unit);
            };
        }
    }

    // --- 2. Compact constructor (most common for validation/normalization) ---
    record Email(String address) {
        Email {
            // No parameter list — components are in scope, assignment happens implicitly after body
            Objects.requireNonNull(address, "address must not be null");
            if (!address.contains("@")) throw new IllegalArgumentException("Invalid email: " + address);
            address = address.toLowerCase().strip(); // you CAN reassign components here
        }
    }

    // --- 3. Custom constructor that delegates to canonical ---
    record FullName(String first, String last) {

        // Compact constructor normalises
        FullName {
            first = capitalize(first);
            last  = capitalize(last);
        }

        // Custom factory-style constructor — must call this(...)
        FullName(String full) {
            this(full.split(" ")[0], full.split(" ")[1]); // delegates to canonical
        }

        private static String capitalize(String s) {
            if (s == null || s.isEmpty()) return s;
            return Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
        }
    }

    // --- 4. Defensive copy in constructor (records + mutable fields) ---
    record TagSet(List<String> tags) {
        TagSet {
            // Defensive copy + make unmodifiable so the record stays immutable
            tags = List.copyOf(tags);
        }
    }

    public static void main(String[] args) {
        // 1. Canonical
        Temperature t = new Temperature(100.1234, "f");
        System.out.println(t);                       // Temperature[value=100.1, unit=F]
        System.out.println(t.toCelsius());

        // 2. Compact
        Email e = new Email("  Alice@Example.COM  ");
        System.out.println(e.address());             // alice@example.com

        try { new Email("not-an-email"); }
        catch (IllegalArgumentException ex) { System.out.println("Caught: " + ex.getMessage()); }

        // 3. Custom delegating constructor
        FullName n1 = new FullName("john", "doe");
        FullName n2 = new FullName("jane smith");    // uses custom constructor
        System.out.println(n1);                      // FullName[first=John, last=Doe]
        System.out.println(n2);                      // FullName[first=Jane, last=Smith]

        // 4. Defensive copy
        var mutableList = new java.util.ArrayList<>(List.of("java", "modern"));
        TagSet ts = new TagSet(mutableList);
        mutableList.add("mutation");                 // won't affect the record
        System.out.println(ts.tags());               // [java, modern]
    }
}
