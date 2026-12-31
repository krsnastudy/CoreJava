package com.prac.core.jdks.jdk8.threads.reentrant;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockAllMethodsDemo {
    // Constructor with fairness policy: true = fair (FIFO), false = unfair (default, faster)
    private final ReentrantLock lock = new ReentrantLock(true);
    private final Condition condition = lock.newCondition();
    private boolean dataReady = false;

    public void demonstrateMethods() {
        // 1. Standard lock() and Reentrancy
        lock.lock();
        try {
            System.out.println("Lock acquired. Is fair? " + lock.isFair());
            System.out.println("Is locked? " + lock.isLocked());
            System.out.println("Held by current thread? " + lock.isHeldByCurrentThread());
            System.out.println("Initial hold count: " + lock.getHoldCount());

            // Re-entering the lock from the same thread increments hold count
            nestedReentry();
        } finally {
            // Always unlock in a finally block to prevent deadlocks on exceptions
            lock.unlock();
            System.out.println("Outer lock released. Hold count: " + lock.getHoldCount());
        }
    }

    private void nestedReentry() {
        lock.lock();
        try {
            System.out.println("Re-entered lock. Hold count: " + lock.getHoldCount());
        } finally {
            lock.unlock();
            System.out.println("Inner lock released. Hold count: " + lock.getHoldCount());
        }
    }

    public void demonstrateTryAndInterruptibleLocks() throws InterruptedException {
//        System.out.println("demonstrateTryAndInterruptibleLocks Hold count: " + lock.getHoldCount());
        // 2. Non-blocking tryLock()
        if (lock.tryLock()) {
            try {
                System.out.println("Acquired immediately via tryLock()");
            } finally {
                lock.unlock();
            }
        } else {
            System.out.println("Could not acquire immediately via tryLock()");
        }

        // 3. Timed tryLock(timeout, unit)
        if (lock.tryLock(500, TimeUnit.MILLISECONDS)) {
            try {
                System.out.println("Acquired within 500ms timeout");
            } finally {
                lock.unlock();
            }
        }

        // 4. Interruptible lock acquisition
        lock.lockInterruptibly();
        try {
            System.out.println("Acquired via lockInterruptibly()");
        } finally {
            lock.unlock();
            System.out.println("demonstrateTryAndInterruptibleLocks lockInterruptibly released. Hold count: " + lock.getHoldCount());
        }
    } //demonstrateTryAndInterruptibleLocks

    public void waitForSignal() throws InterruptedException {
        lock.lock();
        try {
            while (!dataReady) {
                System.out.println("Waiting on Condition... Wait queue length: " 
                    + lock.getWaitQueueLength(condition));
                condition.await(); // Releases lock and waits until signaled
            }
            System.out.println("Condition met! Proceeding.");
        } finally {
            lock.unlock();
        }
    }

    public void sendSignal() {
        lock.lock();
        try {
            System.out.println("Threads waiting for lock: " + lock.getQueueLength());
            System.out.println("Has queued threads? " + lock.hasQueuedThreads());
            System.out.println("Has waiters on condition? " + lock.hasWaiters(condition));

            dataReady = true;
            condition.signalAll(); // Wakes up all threads waiting on this condition
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReentrantLockAllMethodsDemo demo = new ReentrantLockAllMethodsDemo();

        // Run basic lock & reentrancy inspection
        demo.demonstrateMethods();
        System.out.println();
        demo.demonstrateTryAndInterruptibleLocks();

        // Demonstrate Condition await() and signalAll() across threads
        Thread waiter = new Thread(() -> {
            try {
                System.out.println();
                demo.waitForSignal();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Waiter-Thread");

        waiter.start();
        Thread.sleep(200); // Give waiter time to acquire lock and call await()
        demo.sendSignal();
        waiter.join();
    }
}
