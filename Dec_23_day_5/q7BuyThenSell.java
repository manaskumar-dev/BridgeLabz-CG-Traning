/*
7. Stock Price Single Buy-Then-Sell Best Profit
Scenario
Investor Neha reviews daily share prices across 6 trading days ([70, 15, 50, 30, 65, 40]). She may buy on one day and sell strictly on a later day to earn the largest single-trade profit possible (or 0 if prices only drop).
Track the lowest buying price seen so far as you step forward and compare today's potential sale profit against the best seen.
1. Buy Before Sell: Always update minimum price seen strictly up to today.
2. Output: Print best profit and buy/sell prices.
Problem Requirement
Find the maximum profit from one buy followed by one later sell across 6 daily prices.
Sample Input


Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
Sample Output


Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65) */
package Dec_23_day_5;

public class q7BuyThenSell {
    public static void main(String[] args) {

        int[] a = {70, 15, 50, 30, 65, 40};

        int min = a[0];
        int maxProfit = 0;
        int buy = 0;
        int sell = 0;

        for (int i = 1; i < a.length; i++) {

            // Calculate profit if we sell today
            int profit = a[i] - min;

            // Check if this is the best profit
            if (profit > maxProfit) {
                maxProfit = profit;
                buy = min;
                sell = a[i];
            }

            // Update lowest buying price
            if (a[i] < min) {
                min = a[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + maxProfit);
        System.out.println("Buy @ Rs " + buy);
        System.out.println("Sell @ Rs " + sell);
    }
}
