package com.modernJava.virtualthreads;

import java.util.concurrent.Executors;
import java.util.concurrent.StructuredTaskScope;
import java.util.stream.IntStream;

public class VirtualThreadExamples {

    static String fetchData(int id) throws InterruptedException {
        Thread.sleep(100); // simulate I/O
        return "data-" + id;
    }

    public static void main(String[] args) throws Exception {
        // 1. Simple virtual thread
        Thread vt = Thread.ofVirtual().start(() -> System.out.println("Running in: " + Thread.currentThread()));
        vt.join();

        // 2. Virtual thread per task executor — scale to thousands of tasks
        long start = System.currentTimeMillis();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var futures = IntStream.range(0, 100)
                .mapToObj(i -> executor.submit(() -> fetchData(i)))
                .toList();
            for (var f : futures) f.get();
        }
        System.out.println("100 tasks in " + (System.currentTimeMillis() - start) + "ms");

        // 3. StructuredTaskScope — fan-out / fan-in
        try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            var t1 = scope.fork(() -> fetchData(1));
            var t2 = scope.fork(() -> fetchData(2));
            scope.join().throwIfFailed();
            System.out.println("Results: " + t1.get() + ", " + t2.get());
        }
    }
}
