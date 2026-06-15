package com.vandan.lab9.concurrent.ex1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Exercise1 {

    public static void main(String[] args) {
        // Exercise 1: Implement the Multithreading assignments using Executor and ExecutorService interfaces.

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        // Task 1: Timer that refreshes every 10 seconds
        Runnable timerTask = () -> {
            try {
                for (int i = 0; i < 3; i++) { // Run 3 times for demonstration
                    System.out.println("Timer Refresh - Current Time: " + System.currentTimeMillis());
                    Thread.sleep(10000); // 10 seconds
                }
            } catch (InterruptedException e) {
                System.out.println("Timer task interrupted.");
            }
        };

        // Task 2: Simulating CopyDataThread (printing "10 characters are copied" after every 10 characters with 5s delay)
        Runnable copyDataTask = () -> {
            String contentToCopy = "This is some dummy content that is long enough to demonstrate copying.";
            try {
                for (int i = 0; i < contentToCopy.length(); i += 10) {
                    System.out.println("10 characters are copied (or remaining part)");
                    Thread.sleep(5000); // 5 seconds delay
                }
            } catch (InterruptedException e) {
                System.out.println("Copy task interrupted.");
            }
        };

        // Submit tasks to executor
        System.out.println("Submitting tasks to ExecutorService...");
        executorService.submit(timerTask);
        executorService.submit(copyDataTask);

        // Shut down executor
        executorService.shutdown();
        
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
        }
        
        System.out.println("ExecutorService shutdown initiated.");
    }
}
