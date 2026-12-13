package com.capitalone;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LongestIncreasingSubsequenceTest {
    @Test
    public void shouldFindLongestIncreasingSubsequence() {

        LongestIncreasingSubsequence solution =
                new LongestIncreasingSubsequence();

        Assertions.assertEquals(
                2,
                solution.lengthOfLIS(new int[]{3, 2, 1, 4})
        );
    }
}
