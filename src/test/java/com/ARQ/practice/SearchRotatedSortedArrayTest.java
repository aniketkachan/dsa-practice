package com.ARQ.practice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SearchRotatedSortedArrayTest {

    @Test
    public void searchTarget (){
        SearchRotatedSortedArray solution = new SearchRotatedSortedArray();

        Assertions.assertEquals(
                4,
                solution.search(new int[] {4,5,6,7,0,1,2}, 0)
        );
    }

    @Test
    public void searchTargetTest1 (){
        SearchRotatedSortedArray solution = new SearchRotatedSortedArray();

        Assertions.assertEquals(
                -1,
                solution.search(new int[] {4,5,6,7,0,1,2}, 3)
        );
    }

    @Test
    public void searchTargetTest2 (){
        SearchRotatedSortedArray solution = new SearchRotatedSortedArray();

        Assertions.assertEquals(
                5,
                solution.search(new int[] {6,7,0,1,2,4,5}, 4)
        );
    }

    @Test
    public void searchSingleTargetTest3 (){
        SearchRotatedSortedArray solution = new SearchRotatedSortedArray();

        Assertions.assertEquals(
                0,
                solution.search(new int[] {1}, 1)
        );
    }

    @Test
    public void searchEmptyTarget (){
        SearchRotatedSortedArray solution = new SearchRotatedSortedArray();

        Assertions.assertEquals(
                -1,
                solution.search(new int[] {}, 5)
        );
    }

    @Test
    public void searchInSmallWindow (){
        SearchRotatedSortedArray solution = new SearchRotatedSortedArray();

        Assertions.assertEquals(
                1,
                solution.search(new int[] {3,1}, 1)
        );
    }
}
