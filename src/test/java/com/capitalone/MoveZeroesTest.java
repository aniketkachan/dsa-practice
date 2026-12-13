package com.capitalone;

import com.capitalone.easy.MoveZeroes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MoveZeroesTest {

    @Test
    public void shouldMoveAlternateZeros (){
        MoveZeroes solution = new MoveZeroes();
        int[] atctualArray = new int[]{0, 1, 0, 3, 12};
        solution.moveZeroes(atctualArray);
        Assertions.assertArrayEquals(
                new int[]{1, 3, 12, 0, 0},
                atctualArray
        );
    }
    @Test
    public void shouldMoveForNotBeginingWithZero (){
        MoveZeroes solution = new MoveZeroes();
        int[] atctualArray = new int[]{4, 0, 5, 0, 0, 2};
        solution.moveZeroes(atctualArray);
        Assertions.assertArrayEquals(
                new int[]{4, 5, 2, 0, 0, 0},
                atctualArray
        );
    }
}
