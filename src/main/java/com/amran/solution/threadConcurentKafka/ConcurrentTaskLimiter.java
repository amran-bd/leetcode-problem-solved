/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amran.solution.threadConcurentKafka;

import java.util.concurrent.Semaphore;

/**
 *
 * @author amranhossain
 */
public class ConcurrentTaskLimiter {

    private final Semaphore semaphore = new Semaphore(5);

    public void execute(Runnable task)
            throws InterruptedException {

        semaphore.acquire();

        try {
            task.run();
        } finally {
            semaphore.release();
        }
    }

    public int availablePermits() {
        return semaphore.availablePermits();
    }
}

/*


Flux.fromIterable(events)
    .flatMap(
        event -> processEvent(event)
            .timeout(Duration.ofSeconds(3)),
        10
    )
    .doOnNext(result ->
        log.info("Processed: {}", result)
    )
    .doOnError(error ->
        log.error("Processing failed", error)
    );
 
*/