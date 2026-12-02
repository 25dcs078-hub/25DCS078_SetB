package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String[] args) {

        // 1. Create shared sales register
        DaySales sales = new DaySales();

        // 2. Create item arrays
        String[] dineItems = {
            "Pizza", "Soup", "Sushi", "Pasta"
        };

        String[] onlineItems = {
            "Soup", "Pasta", "Burger", "Pizza"
        };

        // 3. Create counters
        Counter[] counters = {
            new DineInCounter(dineItems, sales),
            new OnlineCounter(onlineItems, sales)
        };

        // 4. Create and start threads
        Thread[] threads = new Thread[2];

        for (int i = 0; i < counters.length; i++) {

            threads[i] = new Thread(
                counters[i],
                counters[i].getName()
            );

            threads[i].start();
        }

        // 5. Wait for both threads
        try {

            for (int i = 0; i < threads.length; i++) {
                threads[i].join();
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            return;
        }

        // 6. Print summary
        int totalRejected = 0;

        System.out.println("---- Day summary ----");

        for (Counter c : counters) {

            System.out.println(
                c.getName() + ": " +
                c.getBills() + " bill(s), " +
                c.getRejected() + " rejected, Rs. " +
                c.getAmount()
            );

            totalRejected += c.getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}