package com.prac.core.jdks.jdk8.threads.reentrant;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class BoundedBuffer<T> {
    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public BoundedBuffer(int capacity) {
        this.capacity = capacity;
    }

    public void put(T item) throws InterruptedException {
        lock.lock();
        try {
            // Always check the condition inside a while loop
            while (queue.size() == capacity) {
                System.out.println("Buffer full. Producer waiting...");
                notFull.await(); // Releases lock and waits
            }
            queue.add(item);
            System.out.println("Produced: " + item);
            
            // Signal a waiting consumer that data is available
            notEmpty.signal(); 
        } finally {
            lock.unlock(); // Always unlock in finally
        }
    }

    public T take() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty()) {
                System.out.println("Buffer empty. Consumer waiting...");
                notEmpty.await(); // Releases lock and waits
            }
            T item = queue.remove();
            System.out.println("Consumed: " + item);
            
            // Signal a waiting producer that space is available
            notFull.signal(); 
            return item;
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        BoundedBuffer<Integer> buffer = new BoundedBuffer<>(2);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.put(i);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.take();
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}
