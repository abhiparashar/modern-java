package com.modernJava.streams;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamExamples {

    record Person(String name, int age, String city) {}

    public static void main(String[] args) {
        List<Person> people = List.of(
            new Person("Alice", 30, "NYC"),
            new Person("Bob", 25, "LA"),
            new Person("Carol", 35, "NYC"),
            new Person("Dave", 28, "Chicago"),
            new Person("Eve", 22, "LA")
        );

        // filter + map + collect
        List<String> nycNames = people.stream()
            .filter(p -> p.city().equals("NYC"))
            .map(Person::name)
            .sorted()
            .collect(Collectors.toList());
        System.out.println("NYC: " + nycNames);

        // groupingBy
        Map<String, List<Person>> byCity = people.stream()
            .collect(Collectors.groupingBy(Person::city));
        System.out.println("By city: " + byCity.keySet());

        // average
        OptionalDouble avgAge = people.stream()
            .mapToInt(Person::age)
            .average();
        avgAge.ifPresent(a -> System.out.printf("Avg age: %.1f%n", a));

        // flatMap example
        List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3, 4), List.of(5));
        List<Integer> flat = nested.stream()
            .flatMap(List::stream)
            .toList();
        System.out.println("Flat: " + flat);

        // IntStream range
        int sum = IntStream.rangeClosed(1, 10).sum();
        System.out.println("1..10 sum: " + sum);
    }
}
