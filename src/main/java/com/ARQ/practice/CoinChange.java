package com.ARQ.practice;

import java.util.Arrays;

/*
    Given coin denominations and a target amount, return the fewest coins needed to make that amount.
    - You have unlimited coins of each denomination.
    - Return -1 if the amount cannot be formed.
    - Return 0 for amount 0.
    - Assume denominations are positive integers, the array is non-null, and the amount is non-negative.

    example -
    - coins = [1, 2, 5], amount = 11
        → 3 coins: 5 + 5 + 1
coins = [2], amount = 3
→ -1
coins = [1], amount = 0
→ 0

dp[a] = Math.min(dp[a], dp[a - coin] + 1);      --> Use the best solution for the remaining amount, then add this one coin.

    I store the minimum coin count for each amount, starting with zero coins for amount zero.
    For every larger amount, I try each coin that fits and combine it with the best answer for the remaining amount.
    I take the smallest count. If the target remains unreachable, I return minus one.

    Complexity: O(amount × number of denominations) time and O(amount) auxiliary space.

 */
public class CoinChange {

    public int coinChange(int[] coins, int amount){
        int[] dp = new int[amount + 1]; //The index is the amount; the stored value is the minimum coin count.
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;  //The index is the amount; the stored value is the minimum coin count.

        for (int currentAmount = 1;
             currentAmount <= amount;
             currentAmount++) {

            for (int coin : coins) {
                // Can this coin fit into currentAmount?
                if (coin <= currentAmount){  // If so, update dp[currentAmount].
                    dp[currentAmount] = Math.min(
                            dp[currentAmount],
                            dp[currentAmount - coin] + 1
                    );
                }
            }
        }
        if (dp[amount] == amount + 1){
            return -1;
        }else{
            return dp[amount];
        }
    }
}
