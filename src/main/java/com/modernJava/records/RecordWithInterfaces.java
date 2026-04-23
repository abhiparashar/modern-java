package com.modernJava.records;

import java.util.Comparator;
import java.util.List;

/**
 * TOPIC: Records with Interfaces
 *
 * Records can implement any number of interfaces.
 * This is the main extension point since records can't extend classes.
 * Common patterns:
 *   - Comparable for natural ordering
 *   - Custom interfaces for behaviour
 *   - Sealed interfaces for exhaustive modelling
 */
public class RecordWithInterfaces {

    // --- 1. Comparable ---
    record Version(int major, int minor, int patch) implements Comparable<Version> {
        @Override
        public int compareTo(Version other) {
            int c = Integer.compare(this.major, other.major);
            if (c != 0) return c;
            c = Integer.compare(this.minor, other.minor);
            if (c != 0) return c;
            return Integer.compare(this.patch, other.patch);
        }

        @Override
        public String toString() { return major + "." + minor + "." + patch; }
    }

    // --- 2. Custom functional-style interface ---
    interface Transformable<T> {
        T transform(java.util.function.UnaryOperator<T> op);
    }

    record Box<T>(T value) implements Transformable<T> {
        @Override
        public T transform(java.util.function.UnaryOperator<T> op) {
            return op.apply(value);
        }
    }

    // --- 3. Sealed interface hierarchy — records as the leaf types ---
    sealed interface Result<T> permits Result.Success, Result.Failure {
        record Success<T>(T value) implements Result<T> {}
        record Failure<T>(String error) implements Result<T> {}

        default boolean isSuccess() { return this instanceof Success; }

        default T getOrThrow() {
            return switch (this) {
                case Success<T>(var v)  -> v;
                case Failure<T>(var e)  -> throw new RuntimeException(e);
            };
        }

        default T getOrDefault(T fallback) {
            return switch (this) {
                case Success<T>(var v)  -> v;
                case Failure<T> ignored -> fallback;
            };
        }
    }

    static Result<Integer> divide(int a, int b) {
        if (b == 0) return new Result.Failure<>("Division by zero");
        return new Result.Success<>(a / b);
    }

    public static void main(String[] args) {
        // 1. Comparable
        List<Version> versions = List.of(
            new Version(2, 0, 0),
            new Version(1, 10, 3),
            new Version(1, 9, 0),
            new Version(2, 1, 0)
        );
        versions.stream().sorted().forEach(System.out::println);
        // 1.9.0, 1.10.3, 2.0.0, 2.1.0

        System.out.println("Max: " + versions.stream().max(Comparator.naturalOrder()).orElseThrow());

        System.out.println();

        // 2. Transformable box
        Box<String> box = new Box<>("hello");
        System.out.println(box.transform(String::toUpperCase)); // HELLO
        System.out.println(box.transform(s -> s + "!"));        // hello!

        System.out.println();

        // 3. Result sealed type
        var r1 = divide(10, 2);
        var r2 = divide(10, 0);

        System.out.println(r1.isSuccess());          // true
        System.out.println(r1.getOrThrow());         // 5
        System.out.println(r2.getOrDefault(-1));     // -1

        // Exhaustive switch over Result
        for (var result : List.of(r1, r2)) {
            String msg = switch (result) {
                case Result.Success<Integer>(var v) -> "Got: " + v;
                case Result.Failure<Integer>(var e) -> "Error: " + e;
            };
            System.out.println(msg);
        }
    }
}
