package com.ARQ.practice;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DailyTemperatureTest {

    @Test
    public void checkForEmpty(){
        DailyTemperature solution = new DailyTemperature();
        Assertions.assertArrayEquals(
                new int[]{},
                solution.dailyTemperaturesV1(new int[]{})
        );
    }

    @Test
    public void checkForSingleDay(){
        DailyTemperature solution = new DailyTemperature();
        Assertions.assertArrayEquals(
                new int[]{0},
                solution.dailyTemperaturesV1(new int[]{30})
        );
    }

    @Test
    public void testForIncreasingTemp(){
        DailyTemperature solution = new DailyTemperature();
        Assertions.assertArrayEquals(
                new int[]{1,1,0},
                solution.dailyTemperaturesV1(new int[]{30, 40, 50})
        );
    }

    @Test
    public void testForDecreasingTemp(){
        DailyTemperature solution = new DailyTemperature();
        Assertions.assertArrayEquals(
                new int[]{0,0,0},
                solution.dailyTemperaturesV1(new int[]{50, 40, 30})
        );
    }
    @Test
    public void testForEqualTemp(){
        DailyTemperature solution = new DailyTemperature();
        Assertions.assertArrayEquals(
                new int[]{0,0},
                solution.dailyTemperaturesV1(new int[]{30, 30})
        );
    }
    @Test
    public void testForEqualAndThenWarmerTemp(){
        DailyTemperature solution = new DailyTemperature();
        Assertions.assertArrayEquals(
                new int[]{2,1,0},
                solution.dailyTemperaturesV1(new int[]{30,30,40})
        );
    }
}
