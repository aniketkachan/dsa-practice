package com.ARQ.practice.twopointers;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class TwoSumIITest {

    @Test
    void findsPairInSortedArray() {
        TwoSumII solver = new TwoSumII();

        assertArrayEquals(
                new int[]{1, 2},
                solver.twoSum(new int[]{2, 7, 11, 15}, 9)
        );
    }
    @Test
    void findsPairWithMovingLeftPointer() {
        TwoSumII solver = new TwoSumII();

        assertArrayEquals(
                new int[]{2, 4},
                solver.twoSum(new int[]{1,2,4,7}, 9)
        );
    }
    @Test
    void findsPairWithDuplicates() {
        TwoSumII solver = new TwoSumII();

        assertArrayEquals(
                new int[]{1,2},
                solver.twoSum(new int[]{3,3}, 6)
        );
    }
    @Test
    void findsPairWithNegativeValues() {
        TwoSumII solver = new TwoSumII();

        assertArrayEquals(
                new int[]{1,4},
                solver.twoSum(new int[]{-3,-1,2,4}, 1)
        );
    }
    @Test
    void avoidOverflow() {
        TwoSumII solver = new TwoSumII();

        assertArrayEquals(
                new int[]{1,2},
                solver.twoSum(new int[]{1,2,Integer.MAX_VALUE}, 3)
        );
    }

}
