# Modern Java

A hands-on learning repository for Modern Java — covering features introduced from Java 8 through Java 21+.

## Topics

| Topic | Java Version | Description |
|-------|-------------|-------------|
| Lambdas & Functional Interfaces | Java 8 | `Function`, `Predicate`, `Consumer`, `Supplier` |
| Streams API | Java 8 | `map`, `filter`, `reduce`, collectors |
| Optional | Java 8 | Null-safe value containers |
| Date & Time API | Java 8 | `LocalDate`, `ZonedDateTime`, `Duration` |
| Default & Static Methods | Java 8 | Interface evolution |
| Records | Java 16 | Immutable data classes |
| Sealed Classes | Java 17 | Restricted class hierarchies |
| Pattern Matching | Java 16–21 | `instanceof`, `switch` patterns |
| Text Blocks | Java 15 | Multi-line string literals |
| Virtual Threads | Java 21 | Project Loom, structured concurrency |
| Sequenced Collections | Java 21 | `SequencedCollection`, `SequencedMap` |

## Structure

```
src/
  main/java/
    lambdas/          - Lambda expressions & functional interfaces
    streams/          - Streams API
    optional/         - Optional usage patterns
    datetime/         - Modern date/time
    records/          - Records (Java 16+)
    sealed/           - Sealed classes (Java 17+)
    patterns/         - Pattern matching (Java 16-21)
    textblocks/       - Text blocks (Java 15+)
    virtualthreads/   - Virtual threads & structured concurrency (Java 21+)
```

## Requirements

- Java 21+
- Maven or Gradle (examples use Maven)
