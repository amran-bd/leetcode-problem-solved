/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amran.solution.arrays_dsa;

/**
 *
 * @author amranhossain
 * Maximize Profit with Short Selling

A finance company is carrying out a study on the most profitable short-selling opportunities and would like to acquire a program to do so. Short selling involves borrowing a stock, selling it at a high price, and then buying it back later at a lower price to return to the lender, pocketing the difference as profit. The program must analyze a chronological series of stock values to determine the maximum possible profit achievable through short selling.

You will receive a list as input, containing the stock values arranged in order, from the date of their introduction to the last known value. The values are integers.

You must return the maximal profit p, which will be a positive integer representing the profit made. If no profitable short selling opportunity exists, return 0.

The list can be of significant size (up to 100000 elements). Each value is an integer between 0 and 2^31.

Example stock_prices = (3, 2, 4, 2, 1, 5)

The function must return 3. (Sell at 4, buy at 1)
 */
public class FindMaxProfitOfGivenStockPrices {

    public static long maxProfit(int[] prices) {

        if (prices == null || prices.length < 2) {
            return 0;
        }
        long maximumSeen = prices[0];
        long best = 0;

        for (int i = 1; i < prices.length; i++) {
            long bsp = prices[i];
            if (bsp > maximumSeen) {
                maximumSeen = bsp;
            }

            long profit = maximumSeen - bsp;
            if (profit > best) {
                best = profit;
            }
        }

        return best;
    }

    public static void main(String[] args) {
        // List<Integer> stockPrices = List.of(3, 2, 4, 2, 1, 5); // expected result 3

        int[] stockPrices = {3, 2, 4, 2, 1, 5}; // expected result 3

        IO.println(maxProfit(stockPrices));
    }
}

/*
Complexity O(n)
Space O(1)
*/