package com.modernJava.patterns;

public class PatternMatchingExamples {

    sealed interface Animal permits Dog, Cat, Bird {}
    record Dog(String name) implements Animal {}
    record Cat(String name, boolean indoor) implements Animal {}
    record Bird(String name, String species) implements Animal {}

    static String describe(Object obj) {
        return switch (obj) {
            case Integer i when i < 0  -> "negative int: " + i;
            case Integer i             -> "positive int: " + i;
            case String s when s.isBlank() -> "blank string";
            case String s              -> "string of length " + s.length();
            case int[] arr             -> "int array of size " + arr.length;
            case null                  -> "null";
            default                    -> "unknown: " + obj.getClass().getSimpleName();
        };
    }

    static String describeAnimal(Animal animal) {
        return switch (animal) {
            case Dog(var name)                       -> name + " is a dog";
            case Cat(var name, true)                 -> name + " is an indoor cat";
            case Cat(var name, false)                -> name + " is an outdoor cat";
            case Bird(var name, var species)         -> name + " is a " + species;
        };
    }

    public static void main(String[] args) {
        System.out.println(describe(42));
        System.out.println(describe(-7));
        System.out.println(describe("hello"));
        System.out.println(describe(""));
        System.out.println(describe(null));
        System.out.println(describe(3.14));

        System.out.println(describeAnimal(new Dog("Rex")));
        System.out.println(describeAnimal(new Cat("Whiskers", true)));
        System.out.println(describeAnimal(new Bird("Tweety", "Canary")));
    }
}
