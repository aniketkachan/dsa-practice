package com.ARQ.practice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BuyAndSellStockOneTransactionTest {

    @Test
    public void oneDayProfit(){

        BuyAndSellStockOneTransaction solution = new BuyAndSellStockOneTransaction();
        Assertions.assertEquals(
                5,
                solution.maxProfit(new int[]{7,1,5,3,6,4})
        );
    }

    @Test
    public void noProfit(){

        BuyAndSellStockOneTransaction solution = new BuyAndSellStockOneTransaction();
        Assertions.assertEquals(
                0,
                solution.maxProfit(new int[]{7,6,4,3,1})
        );
    }
    @Test
    public void increasingPrice(){

        BuyAndSellStockOneTransaction solution = new BuyAndSellStockOneTransaction();
        Assertions.assertEquals(
                4,
                solution.maxProfit(new int[]{1,2,3,4,5})
        );
    }
    @Test
    public void samePrice(){

        BuyAndSellStockOneTransaction solution = new BuyAndSellStockOneTransaction();
        Assertions.assertEquals(
                0,
                solution.maxProfit(new int[]{3,3,3})
        );
    }
    @Test
    public void oneDay(){

        BuyAndSellStockOneTransaction solution = new BuyAndSellStockOneTransaction();
        Assertions.assertEquals(
                0,
                solution.maxProfit(new int[]{5})
        );
    }
    @Test
    public void emptyCheck(){

        BuyAndSellStockOneTransaction solution = new BuyAndSellStockOneTransaction();
        Assertions.assertEquals(
                0,
                solution.maxProfit(new int[]{})
        );
    }

    @Test
    public void test1(){

        BuyAndSellStockOneTransaction solution = new BuyAndSellStockOneTransaction();
        Assertions.assertEquals(
                2,
                solution.maxProfit(new int[]{2,4,1})
        );
    }



}
