package com.ARQ.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CoinChangeTest {

    @Test
    void needsNoCoinsForZeroAmount() {
        CoinChange solver = new CoinChange();

        assertEquals(0, solver.coinChange(new int[]{1, 3, 4}, 0));
    }

    @Test
    void findsFewestCoinsRatherThanChoosingLargestFirst() {
        CoinChange solver = new CoinChange();

        assertEquals(2, solver.coinChange(new int[]{1, 3, 4}, 6));
    }

    @Test
    void ifNoCoinsFortheAmount() {
        CoinChange solver = new CoinChange();

        assertEquals(-1, solver.coinChange(new int[]{2}, 3));
    }
    @Test
    void findWithLargestCoin() {
        CoinChange solver = new CoinChange();

        assertEquals(3, solver.coinChange(new int[]{1,2,5}, 11));
    }
    @Test
    void findSameCointAndAmount() {
        CoinChange solver = new CoinChange();

        assertEquals(1, solver.coinChange(new int[]{3}, 3));
    }
    @Test
    void testForTwoCoins() {
        CoinChange solver = new CoinChange();

        assertEquals(2, solver.coinChange(new int[]{2}, 4));
    }
    @Test
    void testNoCoins() {
        CoinChange solver = new CoinChange();

        assertEquals(-1, solver.coinChange(new int[]{}, 7));
    }
    @Test
    void test0Amount() {
        CoinChange solver = new CoinChange();

        assertEquals(0, solver.coinChange(new int[]{}, 0));
    }

}
