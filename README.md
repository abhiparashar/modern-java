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
src/main/java/com/modernJava/
├── lambdas/            - LambdaExamples.java         — Function, Predicate, Consumer, Supplier
├── streams/            - StreamExamples.java          — map, filter, groupingBy, flatMap
├── records/            - RecordBasics.java            — fields, accessors, equals, toString
│                         RecordConstructors.java      — canonical, compact, custom constructors
│                         RecordPatterns.java          — deconstruction in switch (Java 21)
│                         RecordWithInterfaces.java    — Comparable, sealed Result type
├── sealed/             - SealedExamples.java          — sealed interfaces + pattern switch
├── patterns/           - PatternMatchingExamples.java — instanceof & switch patterns, guards
├── virtualthreads/     - VirtualThreadExamples.java   — Loom, StructuredTaskScope
└── practice/           ← PRACTICE EXERCISES (implement the TODOs)
    ├── records/        - RecordsPractice.java         — 6 exercises
    ├── streams/        - StreamsPractice.java         — 7 exercises
    ├── lambdas/        - LambdasPractice.java         — 6 exercises
    ├── patterns/       - PatternsPractice.java        — 4 exercises
    └── sealed/         - SealedPractice.java          — 3 exercises
```

## How to use the practice folder

1. Open a file in `practice/`
2. Read the exercise description in the comments
3. Implement the `TODO` sections
4. Uncomment the corresponding block in `main()` and run to verify

## Requirements

- Java 21+
- Maven (`mvn compile` / `mvn exec:java -Dexec.mainClass=com.modernJava.practice.records.RecordsPractice`)
