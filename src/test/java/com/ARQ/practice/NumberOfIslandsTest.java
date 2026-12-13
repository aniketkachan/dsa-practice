package com.ARQ.practice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NumberOfIslandsTest {

    @Test
    public void findDiagonalLand(){
        NumberOfIslands solution = new NumberOfIslands();

        Assertions.assertEquals(
                2,
                solution.numIslands(
                        new char[][]{
                                {'1','0'},
                                {'0','1'}
                        }
                )
        );
    }

    @Test
    public void countsTwoSeparateIslands(){
        NumberOfIslands solution = new NumberOfIslands();

        Assertions.assertEquals(
                2,
                solution.numIslands( new char[][]
                        {
                                {'1', '1', '0', '0'},
                                {'1', '0', '0', '1'},
                                {'0', '0', '1', '1'}
                        } )
        );
    }
    @Test
    public void testEmptyInput(){
        NumberOfIslands solution = new NumberOfIslands();

        Assertions.assertEquals(
                0,
                solution.numIslands( new char[0][0])
        );
    }
    @Test
    public void testWaterOnly(){
        NumberOfIslands solution = new NumberOfIslands();

        Assertions.assertEquals(
                0,
                solution.numIslands( new char[][]
                        {
                                {'0','0'}
                        } )
        );
    }

    @Test
    public void testSingleLand(){
        NumberOfIslands solution = new NumberOfIslands();

        Assertions.assertEquals(
                1,
                solution.numIslands( new char[][]
                        {
                                {'1'}
                        } )
        );
    }

    @Test
    public void connectedLand(){
        NumberOfIslands solution = new NumberOfIslands();

        Assertions.assertEquals(
                1,
                solution.numIslands( new char[][]
                        {
                                {'1','1'},
                                {'1','0'}
                        } )
        );
    }
    @Test
    public void allLand(){
        NumberOfIslands solution = new NumberOfIslands();

        Assertions.assertEquals(
                1,
                solution.numIslands( new char[][]
                        {
                                {'1','1'},
                                {'1','1'}
                        } )
        );
    }


}
