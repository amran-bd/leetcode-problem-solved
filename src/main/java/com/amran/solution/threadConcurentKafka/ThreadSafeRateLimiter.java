/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amran.solution.threadConcurentKafka;

import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author amranhossain
 */
public class ThreadSafeRateLimiter {

    private final long capacity;
    private final double refillRate;

    private double availableTokens;
    private long lastRefillTime;

    private final ReentrantLock lock = new ReentrantLock();

    public ThreadSafeRateLimiter(long capacity, double refillRate) {

        if (capacity <= 0 || refillRate <= 0) {
            throw new IllegalArgumentException(
                    "Capacity and refill rate must be positive"
            );
        }

        this.capacity = capacity;
        this.refillRate = refillRate;
        this.availableTokens = capacity;
        this.lastRefillTime = System.nanoTime();
    }

    public boolean allowRequest() {
        lock.lock();
        try {
            refill();
            if (availableTokens >= 1) {
                availableTokens--;
                return true;
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    private void refill() {
        long now = System.nanoTime();
        double elapsedSeconds = (now - lastRefillTime) / 1_000_000_000.0;
        double tokensToAdd = elapsedSeconds * refillRate;
        availableTokens = Math.min(capacity, availableTokens + tokensToAdd);
        lastRefillTime = now;
    }

    public static void main(String[] args) {
        var limiter = new ThreadSafeRateLimiter(10, 10);
        for (int i = 0; i < 15; i++) {
            System.out.println("Request " + i + ": "+ limiter.allowRequest()
            );
        }
    }
}

/*
Important concepts to explain:
- Why use ReentrantLock?
- Why use System.nanoTime() instead of System.currentTimeMillis()?
- Why is the token bucket better than a fixed-window limiter?
- How would you distribute rate limiting across multiple backend instances?
Staff-level improvement: Use Redis with an atomic Lua script for a distributed rate limiter. The above implementation is thread-safe only within one JVM.
*/
