package com.prac.core.jdks.jdk5.threads.thread;

public class JoinExample {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            System.out.println("Worker started");

            try {
                Thread.sleep(2000); // Simulates work.
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            System.out.println("Worker finished");
        });

        System.out.println("*********** Main started ***********");

        worker.start();

        // Main waits here until worker finishes.
        worker.join();

        System.out.println("*********** Main continues ***********");
    }
}