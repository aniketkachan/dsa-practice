package com.ARQ.practice.twopointers;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContainerWithMostWaterTest {

    @Test
    void findsMaximumArea() {
        ContainerWithMostWater solver = new ContainerWithMostWater();

        assertEquals(
                49,
                solver.maxArea(new int[]{1,8,6,2,5,4,8,3,7})
        );
    }

    @Test
    void findsMaximumAreaForTwoEqualHeights() {
        ContainerWithMostWater solver = new ContainerWithMostWater();

        assertEquals(
                1,
                solver.maxArea(new int[]{1,1})
        );
    }
    @Test
    void findsMaximumAreaForTwoDifferentHeights() {
        ContainerWithMostWater solver = new ContainerWithMostWater();

        assertEquals(
                3,
                solver.maxArea(new int[]{3,8})
        );
    }
    @Test
    void findsMaximumAreaForAllZeros() {
        ContainerWithMostWater solver = new ContainerWithMostWater();

        assertEquals(
                0,
                solver.maxArea(new int[]{0,0,0})
        );
    }
    @Test
    void findsMaximumAreaForEqualHeightsAcrossaGap() {
        ContainerWithMostWater solver = new ContainerWithMostWater();

        assertEquals(
                10,
                solver.maxArea(new int[]{5,0,5})
        );
    }
    @Test
    void findsMaximumAreaForBestPairIsInside() {
        ContainerWithMostWater solver = new ContainerWithMostWater();

        assertEquals(
                5,
                solver.maxArea(new int[]{1,5,5,1})
        );
    }
    @Test
    void findsMaximumAreaForIncreasingHeights() {
        ContainerWithMostWater solver = new ContainerWithMostWater();

        assertEquals(
                4,
                solver.maxArea(new int[]{1,2,3,4})
        );
    }
}
