/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amran.solution.threadConcurentKafka;

import java.math.BigDecimal;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author amranhossain Problem: Kafka can deliver the same message more than
 * once. Ensure that a betting transaction is processed only once.
 *
 * For example, the same bet placement event arrives twice. We must not deduct
 * the wallet balance twice.
 *
 * For a live coding exercise, we can demonstrate the core logic using an
 * in-memory implementation. In production, use database constraints and
 * transactional persistence.
 */
public class ImpIdempotentKafkaEventProcessor {

    record BetEvent(String eventId, String customerId, BigDecimal amount) {}

    private final Set<String> processedEvents = ConcurrentHashMap.newKeySet();

    private final ConcurrentHashMap<String, BigDecimal> wallets = new ConcurrentHashMap<>();

    public ImpIdempotentKafkaEventProcessor() {
        wallets.put("USER-101", new BigDecimal("1000.00"));
    }

    public boolean process(BetEvent event) {

        // Atomically claim the event ID.
        boolean firstAttempt = processedEvents.add(event.eventId());

        if (!firstAttempt) {
            System.out.println("Duplicate event ignored");
            return false;
        }

        try {
            wallets.compute(event.customerId(),
                    (customerId, balance) -> {

                        if (balance == null) {
                            throw new IllegalArgumentException(
                                    "Customer wallet not found"
                            );
                        }

                        if (balance.compareTo(event.amount()) < 0) {
                            throw new IllegalStateException(
                                    "Insufficient balance"
                            );
                        }

                        return balance.subtract(event.amount());
                    });

            System.out.println("Bet processed successfully");
            return true;

        } catch (RuntimeException exception) {

            // Release the event ID if processing failed.
            processedEvents.remove(event.eventId());

            throw exception;
        }
    }

    public BigDecimal getBalance(String customerId) {
        return wallets.get(customerId);
    }

    public static void main(String[] args) {

        var processor = new ImpIdempotentKafkaEventProcessor();

        var event = new BetEvent(
                "EVENT-001",
                "USER-101",
                new BigDecimal("100.00")
        );

        processor.process(event);
        processor.process(event);

        System.out.println(processor.getBalance("USER-101"));
    }

}

/*
Important: This is an interview-level demonstration, not a fully durable production solution. The in-memory event ID and wallet update are not transactionally persisted together. A crash could cause incorrect behavior.

For a production solution, explain:
1. Create a database table with a unique constraint on event_id.
2. Start a database transaction.
3. Insert the event ID into the processed-events table.
4. Update the wallet balance.
5. Commit both operations together.
6. Commit the Kafka offset only after successful processing.
*/
