package com.capitalone;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SetMatrixZeroesTest {

    @Test
    public void shouldSetMatrixZeroes() {

        SetMatrixZeroes solution = new SetMatrixZeroes();

        int[][] matrix = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        int[][] expected = {
                {1, 0, 1},
                {0, 0, 0},
                {1, 0, 1}
        };

        solution.setZeroes(matrix);

        Assertions.assertArrayEquals(expected, matrix);
    }

}
