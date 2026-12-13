package com.capco.prefixsuffix;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ProductOfArrayExceptSelfTest {

    @Test
    public void shouldWorkForNormalInput(){
        ProductOfArrayExceptSelf solution = new ProductOfArrayExceptSelf();

        Assertions.assertArrayEquals(
                new int[]{24,12,8,6},
                solution.productExceptSelf(new int[]{1,2,3,4})
        );
    }

    @Test
    public void shouldWorkForNegativeAndZero(){
        ProductOfArrayExceptSelf solution = new ProductOfArrayExceptSelf();

        Assertions.assertArrayEquals(
                new int[]{0,0,9,0,0},
                solution.productExceptSelf(new int[]{-1,1,0,-3,3})
        );
    }

    @Test
    public void shouldWorkForInitialZero(){
        ProductOfArrayExceptSelf solution = new ProductOfArrayExceptSelf();

        Assertions.assertArrayEquals(
                new int[]{0,0,0,0},
                solution.productExceptSelf(new int[]{0,0,2,3})
        );
    }

    @Test
    public void shouldWorkForTwoNumbers(){
        ProductOfArrayExceptSelf solution = new ProductOfArrayExceptSelf();

        Assertions.assertArrayEquals(
                new int[]{3,2},
                solution.productExceptSelf(new int[]{2,3})
        );
    }

    @Test
    public void shouldWorkForNegativeNumbers(){
        ProductOfArrayExceptSelf solution = new ProductOfArrayExceptSelf();

        Assertions.assertArrayEquals(
                new int[]{6,3,2},
                solution.productExceptSelf(new int[]{-1,-2,-3})
        );
    }

    @Test
    public void shouldWorkForAllOnes(){
        ProductOfArrayExceptSelf solution = new ProductOfArrayExceptSelf();

        Assertions.assertArrayEquals(
                new int[]{1,1,1},
                solution.productExceptSelf(new int[]{1,1,1})
        );
    }

}
