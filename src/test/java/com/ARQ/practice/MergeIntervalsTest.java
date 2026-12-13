package com.ARQ.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class MergeIntervalsTest {

    @Test
    void mergesEmpty() {
        MergeIntervals solver = new MergeIntervals();

        int[][] actual = solver.merge(
                new int[][]{}
        );

        assertArrayEquals(
                new int[][]{},
                actual
        );
    }

    @Test
    void mergesSingleInterval() {
        MergeIntervals solver = new MergeIntervals();

        int[][] actual = solver.merge(
                new int[][]{ {1,3} }
        );

        assertArrayEquals(
                new int[][]{ {1,3} },
                actual
        );
    }

    @Test
    void mergesTouchingEndpoint() {
        MergeIntervals solver = new MergeIntervals();

        int[][] actual = solver.merge(
                new int[][]{ {1,4}, {4,5} }
        );

        assertArrayEquals(
                new int[][]{ {1,5} },
                actual
        );
    }

    @Test
    void mergesContainedInterval() {
        MergeIntervals solver = new MergeIntervals();

        int[][] actual = solver.merge(
                new int[][]{ {1,10}, {2,3} }
        );

        assertArrayEquals(
                new int[][]{ {1,10} },
                actual
        );
    }

    @Test
    void mergesUnsortedIntervals() {
        MergeIntervals solver = new MergeIntervals();

        int[][] actual = solver.merge(
                new int[][]{ {8,10}, {2,6} , {1,3} }
        );

        assertArrayEquals(
                new int[][]{ {1,6}, {8,10} },
                actual
        );
    }

    @Test
    void mergesChainOfOverlaps() {
        MergeIntervals solver = new MergeIntervals();

        int[][] actual = solver.merge(
                new int[][]{ {1,3}, {2,5}, {4,7} }
        );

        assertArrayEquals(
                new int[][]{{1, 7}},
                actual
        );
    }

    @Test
    void mergesOverlapAfterContainedInterval() {
        MergeIntervals solver = new MergeIntervals();

        assertArrayEquals(
                new int[][]{{1, 10}},
                solver.merge(new int[][]{{1, 10}, {2, 3}, {4, 7}})
        );
    }


}
