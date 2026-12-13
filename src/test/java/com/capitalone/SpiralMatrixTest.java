package com.capitalone;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class SpiralMatrixTest {
    @Test
    public void shouldReturnSpiralOrder() {

        SpiralMatrix solution = new SpiralMatrix();

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        List<Integer> expected =
                List.of(1, 2, 3, 6, 9, 8, 7, 4, 5);

        Assertions.assertEquals(
                expected, solution.spiralOrder(matrix)
        );
    }
}
