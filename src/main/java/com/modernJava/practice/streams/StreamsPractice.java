package com.modernJava.practice.streams;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * PRACTICE: Streams API
 * ======================
 * Each exercise has a TODO. Implement the method body and verify in main().
 * Reference: src/main/java/com/modernJava/streams/StreamExamples.java
 */
public class StreamsPractice {

    record Product(String name, String category, double price, int stock) {}

    static final List<Product> PRODUCTS = List.of(
        new Product("Laptop",    "Electronics", 999.99, 10),
        new Product("Phone",     "Electronics", 699.99, 25),
        new Product("Desk",      "Furniture",   349.99,  5),
        new Product("Chair",     "Furniture",   199.99, 12),
        new Product("Notebook",  "Stationery",    4.99, 200),
        new Product("Pen",       "Stationery",    1.99, 500),
        new Product("Monitor",   "Electronics", 399.99,  8),
        new Product("Headphones","Electronics", 149.99, 30)
    );

    // -------------------------------------------------------------------------
    // Exercise 1
    // Return names of all Electronics products sorted alphabetically.
    // -------------------------------------------------------------------------
    static List<String> electronicsNames() {
        // TODO
        return List.of();
    }

    // -------------------------------------------------------------------------
    // Exercise 2
    // Return the most expensive product (use Optional).
    // -------------------------------------------------------------------------
    static Optional<Product> mostExpensive() {
        // TODO
        return Optional.empty();
    }

    // -------------------------------------------------------------------------
    // Exercise 3
    // Return total value of stock across all products (price * stock).
    // -------------------------------------------------------------------------
    static double totalStockValue() {
        // TODO
        return 0;
    }

    // -------------------------------------------------------------------------
    // Exercise 4
    // Return a Map<category, List<Product>> grouping products by category.
    // -------------------------------------------------------------------------
    static Map<String, List<Product>> byCategory() {
        // TODO
        return Map.of();
    }

    // -------------------------------------------------------------------------
    // Exercise 5
    // Return the average price of products that are in stock (stock > 0).
    // Return 0.0 if no products are in stock.
    // -------------------------------------------------------------------------
    static double averagePriceInStock() {
        // TODO
        return 0;
    }

    // -------------------------------------------------------------------------
    // Exercise 6
    // Return a single comma-separated string of all product names, sorted by price ascending.
    // e.g. "Pen, Notebook, ..."
    // -------------------------------------------------------------------------
    static String namesByPriceAscending() {
        // TODO
        return "";
    }

    // -------------------------------------------------------------------------
    // Exercise 7 (challenge)
    // Return Map<category, Double> with average price per category.
    // -------------------------------------------------------------------------
    static Map<String, Double> avgPriceByCategory() {
        // TODO
        return Map.of();
    }

    public static void main(String[] args) {
        System.out.println("1. Electronics: " + electronicsNames());
        System.out.println("2. Most expensive: " + mostExpensive());
        System.out.printf( "3. Total stock value: %.2f%n", totalStockValue());
        System.out.println("4. By category keys: " + byCategory().keySet());
        System.out.printf( "5. Avg price in stock: %.2f%n", averagePriceInStock());
        System.out.println("6. Names by price: " + namesByPriceAscending());
        System.out.println("7. Avg price by category: " + avgPriceByCategory());
    }
}
