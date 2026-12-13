package com.capitalone;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

public class TopKFrequentElementsTest {

    @Test
    public void shouldFindTopKFrequentElements() {

        TopKFrequentElements solution =
                new TopKFrequentElements();

        int[] result = solution.topKFrequent(
                new int[]{10, 10, 10, 20, 20, 30}, 2
        );

        //We sort the result in the test because the output order is not guaranteed.
        // This test case also exposes your original key-versus-frequency mistake.
        Arrays.sort(result);

        Assertions.assertArrayEquals(
                new int[]{10, 20}, result
        );
    }
}
