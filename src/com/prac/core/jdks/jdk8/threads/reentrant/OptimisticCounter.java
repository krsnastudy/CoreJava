package com.prac.core.jdks.jdk8.threads.reentrant;

import java.util.concurrent.atomic.AtomicInteger;

public class OptimisticCounter {
    private final AtomicInteger count = new AtomicInteger(0);

    public void increment() {
        while (true) {
            int current = count.get();
            int next = current + 1;
            // Succeeds only if no other thread changed 'count' since 'current' was read
            if (count.compareAndSet(current, next)) {
                break;
            }
            // Otherwise loop and retry with the updated value
        }
    }

    public int getCount() {
        return count.get();
    }
}