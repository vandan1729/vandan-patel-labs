package com.vandan.lab8.ex2;

public class Exercise2 {
    public static void main(String[] args) {
        Runnable timer = () -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    System.out.println("Timer: " + java.time.LocalTime.now());
                    Thread.sleep(10000);
                }
            } catch (InterruptedException e) {
                // exit
            }
        };

        Thread t = new Thread(timer);
        t.start();
        try {
            Thread.sleep(31000);
        } catch (InterruptedException ignored) {
        }
        t.interrupt();
        System.out.println("Timer stopped");
    }
}
