/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amran.solution.threadConcurentKafka;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 *
 * @author amranhossain Exercise 3: Concurrent API calls using CompletableFuture
 * Question: Retrieve three independent services concurrently and combine their
 * results.
 */
public class ConcurrentApiCalls {

    private final ExecutorService executor
            = Executors.newFixedThreadPool(10);

    public CompletableFuture<String> getUser() {
        return CompletableFuture.supplyAsync(
                () -> "User data", executor
        );
    }

    public CompletableFuture<String> getWallet() {
        return CompletableFuture.supplyAsync(
                () -> "Wallet data", executor
        );
    }

    public CompletableFuture<String> getBets() {
        return CompletableFuture.supplyAsync(
                () -> "Bet data", executor
        );
    }

    public CompletableFuture<String> dashboard() {

        return getUser().thenCombine(
                getWallet(),
                (user, wallet) -> user + " | " + wallet
        ).thenCombine(
                getBets(),
                (result, bets) -> result + " | " + bets
        );
    }
}
