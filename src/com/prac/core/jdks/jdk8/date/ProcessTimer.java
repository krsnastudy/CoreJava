package com.prac.core.jdks.jdk8.date;

import java.time.Duration;
import java.time.Instant;

public class ProcessTimer {
    public static void main(String[] args) throws InterruptedException {
        // 1. Capture the start time
        Instant start = Instant.now();

        // --- Your process runs here ---
        Thread.sleep(1500); // Simulating a 1.5-second task
        // ------------------------------

        // 2. Capture the end time
        Instant end = Instant.now();

        // 3. Calculate the duration
        Duration timeElapsed = Duration.between(start, end);

        System.out.println("Milliseconds: " + timeElapsed.toMillis());
        System.out.println("Seconds: " + timeElapsed.getSeconds());
    }
}
