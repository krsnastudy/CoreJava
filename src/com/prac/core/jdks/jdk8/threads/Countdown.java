package com.prac.core.jdks.jdk8.threads;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Countdown {

    public static void countdown() {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        scheduler.scheduleAtFixedRate(new Runnable() {
            int countdownStarter = 5;

            @Override
            public void run() {

//				System.out.print(countdownStarter+" ");
                System.out.print(countdownStarter + " ");
                countdownStarter--;

                if (countdownStarter < 0) {
                    System.out.println("Timer Over!");
                    scheduler.shutdown();
                }
            }
        }, 0, 1, TimeUnit.SECONDS);

		/*
		System.out.println("New Scheduler");
		
		scheduler.scheduleAtFixedRate(() -> {
			System.out.println(counter);
			counter--;

			if (counter < 0) {
				System.out.println("Over .....");
				scheduler.shutdown();
			}
		}, 0, 1, TimeUnit.SECONDS);*/
    }

    public static void startCountdown(int startFrom) {
        if (startFrom < 0) {
            throw new IllegalArgumentException("Start value must be non-negative");
        }

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        AtomicInteger count = new AtomicInteger(startFrom);

        scheduler.scheduleAtFixedRate(() -> {
            int current = count.getAndDecrement();
            System.out.print(current + " ");

            if (current < 0) {
                System.out.println("Start Go");
                scheduler.shutdown();
            }
        }, 0, 1, TimeUnit.SECONDS);
    }

    public static void main(String[] args) {
//        startCountdown(counter); // The caller supplies the starting value
        countdown();
    }

} // Countdown

// https://www.delftstack.com/howto/java/countdown-timer-java/