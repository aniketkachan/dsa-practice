package com.ARQ.practice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TwoSumTest {

    @Test
    public void findsPair (){
        TwoSum solver = new TwoSum();

        Assertions.assertArrayEquals(
                new int[]{0, 1}, solver.twoSum(new int[]{2, 7, 11, 15}, 9)
        );
    }
    @Test
    public void findPairawayfromstart   (){
        TwoSum solver = new TwoSum();

        Assertions.assertArrayEquals(
                new int[]{1,2}, solver.twoSum(new int[]{3, 2, 4}, 6)
        );
    }

    @Test
    public void findPairForDuplicateValues   (){
        TwoSum solver = new TwoSum();

        Assertions.assertArrayEquals(
                new int[]{0,1}, solver.twoSum(new int[]{3, 3}, 6)
        );
    }

    @Test
    public void findPairForNegativeValues   (){
        TwoSum solver = new TwoSum();

        Assertions.assertArrayEquals(
                new int[]{0, 2}, solver.twoSum(new int[]{-3, 4, 3, 90}, 0)
        );
    }

    @Test
    public void findPairForTwoZeros   (){
        TwoSum solver = new TwoSum();

        Assertions.assertArrayEquals(
                new int[]{0, 3}, solver.twoSum(new int[]{0, 4, 3, 0}, 0)
        );
    }


}
