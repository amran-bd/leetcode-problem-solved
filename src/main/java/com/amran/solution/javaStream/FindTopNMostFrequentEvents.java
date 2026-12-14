/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amran.solution.javaStream;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 *
 * @author amranhossain
 */
public class FindTopNMostFrequentEvents {

    public static void main(String[] args) {
        List<String> events = List.of(
                "FOOTBALL",
                "TENNIS",
                "FOOTBALL",
                "BASKETBALL",
                "TENNIS",
                "FOOTBALL"
        );

        IO.println(findTopN(events, 2));
    }

    public static List<String> findTopN(List<String> events, int n) {

        if (events == null || n <= 0) {
            return List.of();
        }

        Map<String, Long> frequencies = events.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        return frequencies.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey())
                )
                .limit(n)
                .map(Map.Entry::getKey)
                .toList();
    }
}

/*
Complexity:
- Frequency calculation: O(n)
- Sorting: O(k log k)
- Space: O(k)
Here, k is the number of distinct events.

Staff-level follow-up: What if there are millions of distinct events?

Use a PriorityQueue to maintain only the top N entries, reducing sorting cost to approximately O(k log N).
*/
