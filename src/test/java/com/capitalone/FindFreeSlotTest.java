package com.capitalone;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FindFreeSlotTest {

    @Test
    void shouldFindCommonFreeSlot() {
        FindFreeSlot solution = new FindFreeSlot();
        int[][][] schedule = {
                {{540, 600}, {720, 780}},
                {{570, 630}, {840, 900}},
                {{660, 690}, {780, 840}}
        };

        Assertions.assertArrayEquals(
                new int[]{630, 660},
                solution.findFreeSlot(schedule, 30, 540, 1020)
        );
    }
}
