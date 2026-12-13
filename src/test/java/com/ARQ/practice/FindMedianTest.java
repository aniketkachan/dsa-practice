package com.ARQ.practice;

//import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FindMedianTest {

    @Test
    void returnsSingleNumberAsMedian() {
        FindMedian finder = new FindMedian();

        finder.addNum(6);

        assertEquals(6.0, finder.findMedian(), 0.000001);
    }

    @Test
    void averagesTwoMiddleValuesForEvenCount() {
        FindMedian finder = new FindMedian();

        finder.addNum(6);
        finder.addNum(1);

        assertEquals(3.5, finder.findMedian(), 0.000001);
    }

    @Test
    void returnsMiddleValueForOddCount() {
        FindMedian finder = new FindMedian();

        finder.addNum(6);
        finder.addNum(1);
        finder.addNum(4);

        assertEquals(4.0, finder.findMedian(), 0.000001);
    }

    @Test
    void updatesMedianAfterAnotherInsertion() {
        FindMedian finder = new FindMedian();

        finder.addNum(6);
        finder.addNum(1);
        finder.addNum(4);
        finder.addNum(2);

        assertEquals(3.0, finder.findMedian(), 0.000001);
    }

    @Test
    void avoidsOverflowWhenAveraging() {
        FindMedian finder = new FindMedian();

        finder.addNum(Integer.MAX_VALUE);
        finder.addNum(Integer.MAX_VALUE);

        assertEquals(
                (double) Integer.MAX_VALUE,
                finder.findMedian(),
                0.000001
        );
    }

    @Test
    void averagesTwoMiddleNegativeValuesForEvenCount() {
        FindMedian finder = new FindMedian();

        finder.addNum(-6);
        finder.addNum(-1);

        assertEquals(-3.5, finder.findMedian(), 0.000001);
    }

    @Test
    void averagesTwoMiddleDuplicateValuesForEvenCount() {
        FindMedian finder = new FindMedian();

        finder.addNum(6);
        finder.addNum(6);

        assertEquals(6, finder.findMedian(), 0.000001);
    }

    @Test
    void averagesTwoMiddleNegativeValuesForEvenCount1() {
        FindMedian finder = new FindMedian();

        finder.addNum(6);
        finder.addNum(-1);

        assertEquals(2.5, finder.findMedian(), 0.000001);
    }

}
