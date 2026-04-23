package com.modernJava.practice.lambdas;

import java.util.List;
import java.util.function.*;

/**
 * PRACTICE: Lambdas & Functional Interfaces
 * ==========================================
 * Fill in the TODO lambdas and verify the output in main().
 * Reference: src/main/java/com/modernJava/lambdas/LambdaExamples.java
 */
public class LambdasPractice {

    // -------------------------------------------------------------------------
    // Exercise 1 — Function composition
    // Build a pipeline: trim → toUpperCase → append "!"
    // Use Function.andThen() to chain them.
    // -------------------------------------------------------------------------
    static Function<String, String> buildPipeline() {
        // TODO
        return Function.identity();
    }

    // -------------------------------------------------------------------------
    // Exercise 2 — Predicate composition
    // Create a predicate that returns true if a string:
    //   - is not null AND not blank AND has length > 3
    // Use Predicate.and() / negate() — no if-statements.
    // -------------------------------------------------------------------------
    static Predicate<String> validString() {
        // TODO
        return s -> false;
    }

    // -------------------------------------------------------------------------
    // Exercise 3 — Write a generic method that applies a Function n times
    // applyN(f, value, 3) means f(f(f(value)))
    // -------------------------------------------------------------------------
    static <T> T applyN(UnaryOperator<T> f, T value, int n) {
        // TODO
        return value;
    }

    // -------------------------------------------------------------------------
    // Exercise 4 — Supplier as lazy initialisation
    // Write a method that takes a Supplier<String> and only calls it
    // (prints the value) if a boolean flag is true.
    // -------------------------------------------------------------------------
    static void printIfEnabled(boolean enabled, Supplier<String> messageSupplier) {
        // TODO
    }

    // -------------------------------------------------------------------------
    // Exercise 5 — BiFunction
    // Write a BiFunction that takes two Lists<Integer> and returns a new list
    // containing only elements present in BOTH lists (intersection).
    // -------------------------------------------------------------------------
    static BiFunction<List<Integer>, List<Integer>, List<Integer>> intersection() {
        // TODO
        return (a, b) -> List.of();
    }

    // -------------------------------------------------------------------------
    // Exercise 6 — Method references
    // Given the list below, use ONLY method references (no lambdas) to:
    //   a) filter non-blank strings
    //   b) convert each to uppercase
    //   c) print each one
    // -------------------------------------------------------------------------
    static void methodRefExercise() {
        List<String> words = List.of("hello", "", "world", "  ", "java");
        // TODO: words.stream()...
    }

    public static void main(String[] args) {
        // 1
        System.out.println(buildPipeline().apply("  hello  ")); // HELLO!

        // 2
        System.out.println(validString().test("hi"));      // false (too short)
        System.out.println(validString().test("java"));    // true
        System.out.println(validString().test(""));        // false
        System.out.println(validString().test(null));      // false

        // 3
        System.out.println(applyN(x -> x * 2, 1, 5));     // 32
        System.out.println(applyN(String::toUpperCase, "a", 3)); // A

        // 4
        printIfEnabled(true,  () -> "expensive message computed!");
        printIfEnabled(false, () -> { throw new RuntimeException("should not run"); });

        // 5
        var a = List.of(1, 2, 3, 4, 5);
        var b = List.of(3, 4, 5, 6, 7);
        System.out.println(intersection().apply(a, b)); // [3, 4, 5]

        // 6
        methodRefExercise(); // HELLO, WORLD, JAVA
    }
}
