package com.zepz.dsa.practice;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MergeIntervalsTest {

    private final DSAPractice solution = new DSAPractice();

    @Test
    void testStandardIntervals() {
        int[][] input = {
                {1, 3}, {2, 6}, {8, 10}, {15, 18}
        };

        int[][] expected = {
                {1, 6}, {8, 10}, {15, 18}
        };

        assertArrayEquals(expected, solution.merge(input));
    }

    @Test
    void testTouchingIntervals() {
        int[][] input = {{1, 4}, {4, 5}};
        int[][] expected = {{1, 5}};

        assertArrayEquals(expected, solution.merge(input));
    }

    @Test
    void testFullyContainedInterval() {
        int[][] input = {{1, 10}, {2, 3}};
        int[][] expected = {{1, 10}};

        assertArrayEquals(expected, solution.merge(input));
    }

    @Test
    void testSingleInterval() {
        int[][] input = {{5, 7}};
        int[][] expected = {{5, 7}};

        assertArrayEquals(expected, solution.merge(input));
    }

    @Test
    void testEmptyIntervals() {
        int[][] input = {};
        int[][] expected = {};

        assertArrayEquals(expected, solution.merge(input));
    }

    @Test
    void testUnsortedIntervals() {
        int[][] input = {
                {8, 10}, {1, 3}, {15, 18}, {2, 6}
        };

        int[][] expected = {
                {1, 6}, {8, 10}, {15, 18}
        };

        assertArrayEquals(expected, solution.merge(input));
    }

    @Test
    void testMultipleOverlappingIntervals() {
        int[][] input = {
                {1, 4}, {2, 5}, {3, 6}, {7, 9}
        };

        int[][] expected = {
                {1, 6}, {7, 9}
        };

        assertArrayEquals(expected, solution.merge(input));
    }

    @Test
    void testNegativeIntervals() {
        int[][] input = {
                {-10, -5}, {-7, -2}, {1, 3}
        };

        int[][] expected = {
                {-10, -2}, {1, 3}
        };

        assertArrayEquals(expected, solution.merge(input));
    }

    @Test
    void testSameStartDifferentEnd() {
        int[][] input = {
                {1, 3}, {1, 5}, {1, 2}
        };

        int[][] expected = {{1, 5}};

        assertArrayEquals(expected, solution.merge(input));
    }
}
