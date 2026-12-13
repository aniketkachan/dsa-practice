package com.ARQ.practice.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SubArraySumEqualsKTest {
    @Test
    void countsAllZeroSumSubarrays() {
        SubArraySumEqualsK solver = new SubArraySumEqualsK();

        assertEquals(3, solver.subarraySum(new int[]{0, 0}, 0));
    }

    @Test
    void countsAllOneSumSubarrays() {
        SubArraySumEqualsK solver = new SubArraySumEqualsK();

        assertEquals(2, solver.subarraySum(new int[]{1,1,1}, 2));
    }

    @Test
    void countsIncreasingOrderSumSubarrays() {
        SubArraySumEqualsK solver = new SubArraySumEqualsK();

        assertEquals(2, solver.subarraySum(new int[]{1,2,3}, 3));
    }

    @Test
    void countsNegativeNumberSumSubarrays() {
        SubArraySumEqualsK solver = new SubArraySumEqualsK();

        assertEquals(3, solver.subarraySum(new int[]{1,-1,1}, 1));
    }

    @Test
    void countsTargetZeroSumSubarrays() {
        SubArraySumEqualsK solver = new SubArraySumEqualsK();

        assertEquals(1, solver.subarraySum(new int[]{1,-1}, 0));
    }

    @Test
    void countsSingleNumberSumSubarrays() {
        SubArraySumEqualsK solver = new SubArraySumEqualsK();

        assertEquals(1, solver.subarraySum(new int[]{5}, 5));
    }

    @Test
    void countsUnknownTargetSumSubarrays() {
        SubArraySumEqualsK solver = new SubArraySumEqualsK();

        assertEquals(0, solver.subarraySum(new int[]{1,2}, 10));
    }

    @Test
    void countsEmptySumSubarrays() {
        SubArraySumEqualsK solver = new SubArraySumEqualsK();

        assertEquals(0, solver.subarraySum(new int[]{}, 0));
    }
}
