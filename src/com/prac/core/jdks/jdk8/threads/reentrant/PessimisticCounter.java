package com.prac.core.jdks.jdk8.threads.reentrant;

import java.util.concurrent.locks.ReentrantLock;

public class PessimisticCounter {
    private int count = 0;
    private final ReentrantLock lock = new ReentrantLock();

    public void increment() {
        lock.lock(); // Acquire lock before touching shared state
        try {
            count++;
        } finally {
            lock.unlock(); // Always release in a finally block
        }
    }

    public int getCount() {
        lock.lock();
        try {
            return count;
        } finally {
            lock.unlock();
        }
    }
}