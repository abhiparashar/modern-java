package com.modernJava.records;

/**
 * TOPIC: Record Basics
 *
 * A record is a concise way to declare an immutable data class.
 * The compiler auto-generates:
 *   - canonical constructor
 *   - accessor methods (no "get" prefix)
 *   - equals(), hashCode(), toString()
 *
 * Restrictions:
 *   - implicitly final (cannot be extended)
 *   - cannot extend any class (already extends Record)
 *   - fields are implicitly private and final
 *   - can implement interfaces
 */
public class RecordBasics {

    // --- 1. Simplest record ---
    record Point(double x, double y) {}

    // --- 2. Record with compact canonical constructor (validation) ---
    record Range(int min, int max) {
        Range {
            if (min > max) throw new IllegalArgumentException("min must be <= max, got: " + min + " > " + max);
        }
    }

    // --- 3. Record with custom methods ---
    record Money(double amount, String currency) {
        Money add(Money other) {
            if (!this.currency.equals(other.currency))
                throw new IllegalArgumentException("Currency mismatch");
            return new Money(this.amount + other.amount, this.currency);
        }

        boolean isPositive() { return amount > 0; }

        @Override
        public String toString() {
            return String.format("%.2f %s", amount, currency);
        }
    }

    // --- 4. Record implementing an interface ---
    interface Printable {
        void print();
    }

    record Person(String name, int age) implements Printable {
        @Override
        public void print() {
            System.out.println("Person: " + name + ", age " + age);
        }
    }

    // --- 5. Generic record ---
    record Pair<A, B>(A first, B second) {
        Pair<B, A> swap() { return new Pair<>(second, first); }
    }

    public static void main(String[] args) {
        // 1. Basic usage
        Point p = new Point(3.0, 4.0);
        System.out.println(p);              // Point[x=3.0, y=4.0]
        System.out.println(p.x());          // accessor — not getX()
        System.out.println(p.y());

        // equals/hashCode are value-based
        System.out.println(p.equals(new Point(3.0, 4.0))); // true
        System.out.println(p.equals(new Point(1.0, 2.0))); // false

        // 2. Validation in compact constructor
        try {
            new Range(10, 5); // throws
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        Range r = new Range(1, 10);
        System.out.println(r);              // Range[min=1, max=10]

        // 3. Custom methods
        Money m1 = new Money(10.50, "USD");
        Money m2 = new Money(4.25, "USD");
        System.out.println(m1.add(m2));     // 14.75 USD
        System.out.println(m1.isPositive()); // true

        // 4. Interface implementation
        Person alice = new Person("Alice", 30);
        alice.print();

        // 5. Generic record
        Pair<String, Integer> pair = new Pair<>("hello", 42);
        System.out.println(pair);                 // Pair[first=hello, second=42]
        System.out.println(pair.swap());          // Pair[first=42, second=hello]
    }
}
