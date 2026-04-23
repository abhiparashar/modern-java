package com.modernJava.lambdas;

import java.util.List;
import java.util.function.*;

public class LambdaExamples {

    public static void main(String[] args) {
        // Function<T, R> — takes T, returns R
        Function<String, Integer> strLen = String::length;
        System.out.println(strLen.apply("Modern Java"));

        // Predicate<T> — takes T, returns boolean
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println(isEven.test(4));

        // Consumer<T> — takes T, returns nothing
        Consumer<String> printer = System.out::println;
        printer.accept("Hello from Consumer");

        // Supplier<T> — takes nothing, returns T
        Supplier<List<String>> listSupplier = List::of;
        System.out.println(listSupplier.get());

        // BiFunction<T, U, R>
        BiFunction<Integer, Integer, Integer> add = Integer::sum;
        System.out.println(add.apply(3, 7));

        // UnaryOperator — Function where input and output are same type
        UnaryOperator<String> toUpper = String::toUpperCase;
        System.out.println(toUpper.apply("modern java"));
    }
}
