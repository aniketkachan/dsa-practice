package com.ARQ.practice;

/*
    You’re given an array where prices[i] is the stock price on day i. Choose one day to buy and a later day to sell, maximising your profit.
    e.g. Prices: [7, 1, 5, 3, 6, 4] - Buy at 1, sell later at 6: profit = 5.

    one transaction
    I scan prices once, tracking the lowest price seen so far and the best profit.
    For each day, I calculate the profit from selling at today’s price using the lowest earlier buying price.
    I update the best profit, then update the minimum price for future days. Starting profit at zero handles cases where no profitable trade exists.
    Complexity: O(n) time and O(1) auxiliary space.

    Unlimited transactions -
    you may buy and sell multiple times, but can hold at most one share at a time.
    you may sell and buy again on the same day, provided you hold at most one share at a time.
    e.g. [7, 1, 5, 3, 6, 4] -> You can earn 7: buy at 1, sell at 5; buy at 3, sell at 6.

    Algorithm pattern - Greedy / Running Minimum
 */
public class BuyAndSellStockOneTransaction {

    public int maxProfit(int[] prices){

        if (prices.length == 0){
            return 0;
        }
        int minPrice = prices[0];
        int maxProfit = 0; //if no profit

        for (int i = 1; i< prices.length; i ++){
            int todaysProfit = prices[i]-minPrice;
            maxProfit = Math.max(maxProfit, todaysProfit);
            minPrice = Math.min(minPrice, prices[i]);
        }
        return maxProfit;
    }


}
