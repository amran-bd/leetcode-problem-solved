/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amran.solution.threadConcurentKafka;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author amranhossain
 * Fetch customer information, wallet balance, and active bets concurrently, then combine the results.
 */
public class ConcurrentDashboardUsingCompletableFuture {

    private final ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

    record User(String id, String name) {}

    record Wallet(BigDecimal balance) {}

    record Bet(String event, BigDecimal amount) {}

    record Dashboard(User user, Wallet wallet, List<Bet> bets) {}

    public CompletableFuture<Dashboard> getDashboard(String userId) {

        CompletableFuture<User> userFuture
                = CompletableFuture.supplyAsync(
                        () -> getUser(userId), executor
                );

        CompletableFuture<Wallet> walletFuture
                = CompletableFuture.supplyAsync(
                        () -> getWallet(userId), executor
                );

        CompletableFuture<List<Bet>> betsFuture
                = CompletableFuture.supplyAsync(
                        () -> getActiveBets(userId), executor
                );

        return CompletableFuture.allOf(userFuture, walletFuture, betsFuture)
                .thenApply(ignored -> new Dashboard(
                        userFuture.join(),
                        walletFuture.join(),
                        betsFuture.join()
                ));
    }

    private User getUser(String id) {
        return new User(id, "Amran");
    }

    private Wallet getWallet(String id) {
        return new Wallet(new BigDecimal("500.00"));
    }

    private List<Bet> getActiveBets(String id) {
        return List.of(new Bet("Football", new BigDecimal("50.00"))
        );
    }

    public void shutdown() {
        executor.shutdown();
    }
    
    public static void main(String[] args) {
        var dashboard = new ConcurrentDashboardUsingCompletableFuture();

        try {
            Dashboard result = dashboard.getDashboard("USER-101")
                .orTimeout(2, TimeUnit.SECONDS)
                .join();

            System.out.println(result);

        } finally {
            dashboard.shutdown();
        }
    }
}

/*
Why this is interesting for LeoVegas:

A betting application may need to aggregate several backend services to construct a customer dashboard.

Instead of waiting sequentially:
- User service: 200 ms
- Wallet service: 300 ms
- Betting service: 250 ms
Concurrent execution can bring the total latency closer to the slowest individual call, assuming sufficient resources.

Potential follow-up questions:
1. How do you handle partial failures?
2. How do you implement fallback?
3. How do you prevent thread exhaustion?
4. CompletableFuture vs Reactor Mono?
5. When would you use virtual threads?
Note: This example uses virtual threads for blocking-style tasks. It is not a replacement for non-blocking reactive I/O.
*/
