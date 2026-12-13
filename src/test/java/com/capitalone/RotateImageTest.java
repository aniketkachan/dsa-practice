package com.capitalone;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RotateImageTest {

    @Test
    public void shouldRotateMatrixClockwise() {

        RotateImage solution = new RotateImage();

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] expected = {
                {7, 4, 1},
                {8, 5, 2},
                {9, 6, 3}
        };

        solution.rotate(matrix);

        Assertions.assertArrayEquals(expected, matrix); //supports deep comparison of multidimensional arrays.
    }
}
