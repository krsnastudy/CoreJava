package com.prac.core.problem.companies.CTS.apr2021;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumerDemo {
    private static final int POISON_PILL = -1;

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);

        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    int item = queue.take(); // Waits until an item is available

                    if (item == POISON_PILL) {
                        System.out.println("Consumer: no more items");
                        break;
                    }

                    System.out.println("Consumer received: " + item);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer interrupted");
            }
        }, "Consumer");

        Thread producer = new Thread(() -> {
            try {
                for (int item = 1; item <= 10; item++) {
                    queue.put(item); // Waits if the bounded queue is full
                    System.out.println("Producer sent: " + item);
                }

                queue.put(POISON_PILL); // Tell the consumer to stop
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Producer interrupted");
            }
        }, "Producer");

        consumer.start();
        producer.start();

        producer.join();
        consumer.join();
    }
}