package com.ARQ.practice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BuyAndSellStockMultipleTransactionTest {

    @Test
    public void test1(){

        BuyAndSellStockMultipleTransaction solution = new BuyAndSellStockMultipleTransaction();
        Assertions.assertEquals(
                7,
                solution.maxProfitForUnlimitedTransactions(new int[]{7, 1, 5, 3, 6, 4})
        );
    }

    @Test
    public void test2(){
        BuyAndSellStockMultipleTransaction solution = new BuyAndSellStockMultipleTransaction();
        Assertions.assertEquals(
                3,
                solution.maxProfitForUnlimitedTransactions(new int[]{1,2,3,4})
        );
    }
    @Test
    public void alternateSmallValues(){
        BuyAndSellStockMultipleTransaction solution = new BuyAndSellStockMultipleTransaction();
        Assertions.assertEquals(
                5,
                solution.maxProfitForUnlimitedTransactions(new int[]{1,3,2,5})
        );
    }

    @Test
    public void highToLow(){
        BuyAndSellStockMultipleTransaction solution = new BuyAndSellStockMultipleTransaction();
        Assertions.assertEquals(
                0,
                solution.maxProfitForUnlimitedTransactions(new int[]{5,4,3})
        );
    }
    @Test
    public void sameStockPrice(){
        BuyAndSellStockMultipleTransaction solution = new BuyAndSellStockMultipleTransaction();
        Assertions.assertEquals(
                0,
                solution.maxProfitForUnlimitedTransactions(new int[]{3,3,3})
        );
    }
    @Test
    public void emptyCheck(){
        BuyAndSellStockMultipleTransaction solution = new BuyAndSellStockMultipleTransaction();
        Assertions.assertEquals(
                0,
                solution.maxProfitForUnlimitedTransactions(new int[]{})
        );
    }

}
