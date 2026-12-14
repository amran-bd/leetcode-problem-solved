/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amran.solution.threadConcurentKafka;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 *
 * @author amranhossain Exercise 2: Implement a bounded Producer-Consumer
 * Question: Multiple producers generate betting events while consumers process
 * them. Prevent the queue from growing indefinitely.
 */
public class BettingEventProcessor {

    private final BlockingQueue<String> queue = new ArrayBlockingQueue<>(100);

    public void publish(String event) throws InterruptedException {
        queue.put(event);
    }

    public void startConsumer() {

        Thread.ofPlatform().start(() -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {

                    String event = queue.take();

                    process(event);
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    private void process(String event) {
        System.out.println("Processing: " + event);
    }

    public static void main(String[] args)
            throws InterruptedException {

        var processor = new BettingEventProcessor();

        processor.startConsumer();

        processor.publish("BET-001");
        processor.publish("BET-002");
        processor.publish("BET-003");
    }
}
