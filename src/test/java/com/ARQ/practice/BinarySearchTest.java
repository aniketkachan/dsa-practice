package com.ARQ.practice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BinarySearchTest {

    @Test
    public void testSearch (){
        BinarySearch solution = new BinarySearch();

        Assertions.assertEquals(
                4,
                solution.search(new int[]{-1,0,3,5,9,12}, 9)
        );
    }

    @Test
    public void testSearchNotExist (){
        BinarySearch solution = new BinarySearch();

        Assertions.assertEquals(
                -1,
                solution.search(new int[]{-1,0,3,5,9,12}, 2)
        );
    }

    @Test
    public void searchEmpty (){
        BinarySearch solution = new BinarySearch();

        Assertions.assertEquals(
                -1,
                solution.search(new int[]{}, 2)
        );
    }
    @Test
    public void searchSingleNumber (){
        BinarySearch solution = new BinarySearch();

        Assertions.assertEquals(
                0,
                solution.search(new int[]{5}, 5)
        );
    }

    @Test
    public void searchSingleWithInvalidTarget (){
        BinarySearch solution = new BinarySearch();

        Assertions.assertEquals(
                -1,
                solution.search(new int[]{5}, 4)
        );
    }
    @Test
    public void searchLeftBoundaryTarget (){
        BinarySearch solution = new BinarySearch();

        Assertions.assertEquals(
                0,
                solution.search(new int[]{1,3}, 1)
        );
    }
    @Test
    public void searchRightBoundaryTarget (){
        BinarySearch solution = new BinarySearch();

        Assertions.assertEquals(
                1,
                solution.search(new int[]{1,3}, 3)
        );
    }
}
