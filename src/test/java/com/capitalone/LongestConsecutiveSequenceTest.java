package com.capitalone;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LongestConsecutiveSequenceTest {

    LongestConsecutiveSequence solution;
    @BeforeEach
    void setup(){
        solution = new LongestConsecutiveSequence();
    }
    @Test
    void shouldFindLongestConsecutiveSequence() {

        LongestConsecutiveSequence solution =
                new LongestConsecutiveSequence();

        int[] nums = {100, 4, 200, 1, 3, 2};

        assertEquals(4, solution.longestConsecutive(nums));
    }

    @Test
    void shouldHandleDuplicateNumbers() {
        assertEquals(3,
                solution.longestConsecutive(new int[]{1, 2, 2, 3}));
    }

    @Test
    void shouldHandleNegativeNumbers() {
        assertEquals(3,
                solution.longestConsecutive(new int[]{-3, -1, -2, 5, 6}));
    }

    @Test
    void shouldHandleEmptyArray() {
        assertEquals(0,
                solution.longestConsecutive(new int[]{}));
    }

    @Test
    void shouldHandleDisconnectedNumbers() {
        assertEquals(1,
                solution.longestConsecutive(new int[]{10, 20, 30}));
    }

    @Test
    void shouldHandleMultipleConsecutiveSequences() {
        assertEquals(4,
                solution.longestConsecutive(
                        new int[]{1, 2, 3, 10, 11, 12, 13}));
    }

    @Test
    void shouldHandleDuplicateStartingElements() {
        assertEquals(5,
                solution.longestConsecutive(
                        new int[]{1, 1, 1, 2, 3, 4, 5}));
    }
}
