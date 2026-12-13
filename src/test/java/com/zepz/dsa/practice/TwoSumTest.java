package com.zepz.dsa.practice;


import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TwoSumTest {

    private final DSAPractice solution = new DSAPractice();

    private void assertValidPair(int[] nums, int target, int[] result) {
        assertNotNull(result);
        assertEquals(2, result.length);

        int i = result[0];
        int j = result[1];

        assertTrue(i >= 0 && i < nums.length);
        assertTrue(j >= 0 && j < nums.length);
        assertNotEquals(i, j, "Must use two different indices");

        assertEquals(target, (long) nums[i] + nums[j]);
    }

    @Test
    void testBasicTwoSum() {
        int[] nums = {2, 7, 11, 15};
        assertValidPair(nums, 9, solution.twoSum(nums, 9));
    }

    @Test
    void testUnsortedArray() {
        int[] nums = {3, 2, 4};
        assertValidPair(nums, 6, solution.twoSum(nums, 6));
    }

    @Test
    void testDuplicateNumbers() {
        int[] nums = {3, 3};
        assertValidPair(nums, 6, solution.twoSum(nums, 6));
    }

    @Test
    void testNegativeNumbers() {
        int[] nums = {-3, 4, 3, 90};
        assertValidPair(nums, 0, solution.twoSum(nums, 0));
    }

    @Test
    void testZeroTarget() {
        int[] nums = {0, 4, 3, 0};
        assertValidPair(nums, 0, solution.twoSum(nums, 0));
    }

    @Test
    void testLargeNumbers() {
        int[] nums = {1_000_000, 500_000, -500_000};
        assertValidPair(nums, 500_000, solution.twoSum(nums, 500_000));
    }
}
