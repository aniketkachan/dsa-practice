package com.zepz.dsa.practice;


import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ThreeSumTest {

    private final DSAPractice solution = new DSAPractice();

    private void assertTripletsEqual(
            List<List<Integer>> expected,
            List<List<Integer>> actual) {

        Set<List<Integer>> expectedSet = new HashSet<>();
        for (List<Integer> triplet : expected) {
            List<Integer> sorted = new ArrayList<>(triplet);
            Collections.sort(sorted);
            expectedSet.add(sorted);
        }

        Set<List<Integer>> actualSet = new HashSet<>();
        for (List<Integer> triplet : actual) {
            assertEquals(3, triplet.size());

            List<Integer> sorted = new ArrayList<>(triplet);
            Collections.sort(sorted);

            assertEquals(0L, sorted.stream()
                    .mapToLong(Integer::longValue).sum());

            actualSet.add(sorted);
        }

        assertEquals(actual.size(), actualSet.size(),
                "Duplicate triplets found");

        assertEquals(expectedSet, actualSet);
    }

    @Test
    void testStandardInput() {
        int[] nums = {-1, 0, 1, 2, -1, -4};

        assertTripletsEqual(
                List.of(
                        List.of(-1, -1, 2),
                        List.of(-1, 0, 1)
                ),
                solution.threeSumOn2(nums)
        );
    }

    @Test
    void testAllZeros() {
        int[] nums = {0, 0, 0, 0};

        assertTripletsEqual(
                List.of(List.of(0, 0, 0)),
                solution.threeSumOn2(nums)
        );
    }

    @Test
    void testNoValidTriplet() {
        int[] nums = {1, 2, 3};

        assertTripletsEqual(
                List.of(),
                solution.threeSumOn2(nums)
        );
    }

    @Test
    void testDuplicateValues() {
        int[] nums = {-2, 0, 0, 2, 2};

        assertTripletsEqual(
                List.of(List.of(-2, 0, 2)),
                solution.threeSumOn2(nums)
        );
    }

    @Test
    void testLessThanThreeElements() {
        assertTripletsEqual(
                List.of(),
                solution.threeSumOn2(new int[]{1, 2})
        );
    }

    @Test
    void testEmptyArray() {
        assertTripletsEqual(
                List.of(),
                solution.threeSumOn2(new int[]{})
        );
    }

    @Test
    void testIntegerBoundaries() {
        int[] nums = {
                Integer.MIN_VALUE,
                1,
                Integer.MAX_VALUE,
                0
        };

        assertTripletsEqual(
                List.of(List.of(
                        Integer.MIN_VALUE, 1, Integer.MAX_VALUE
                )),
                solution.threeSumOn2(nums)
        );
    }
}

