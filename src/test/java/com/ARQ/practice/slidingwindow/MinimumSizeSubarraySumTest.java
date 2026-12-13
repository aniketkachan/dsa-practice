package com.ARQ.practice.slidingwindow;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MinimumSizeSubarraySumTest {

    @Test
    void findsShortestQualifyingSubarray() {
        MinimumSizeSubarraySum solver = new MinimumSizeSubarraySum();

        assertEquals(
                2,
                solver.minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3})
        );
    }

    @Test
    void preservesEarlierShorterWindow() {
        MinimumSizeSubarraySum solver = new MinimumSizeSubarraySum();

        assertEquals(
                1,
                solver.minSubArrayLen(7, new int[]{7, 1, 2, 4})
        );
    }

    //TODO
    /*| Target | Numbers | Expected |
      |---:|---|---:|
            | `7` | `[2,3,1,2,4,3]` | `2` |
            | `7` | `[7,1,2,4]` | `1` |
            | `10` | `[1,2,3]` | `0` |
            | `5` | `[]` | `0` |
            | `6` | `[1,2,3]` | `3` |
            | `5` | `[8]` | `1` |

     */
}
