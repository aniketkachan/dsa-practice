package com.ARQ.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LongestSubstringTest {

    @Test
    void findsLongestUniqueSubstring() {
        LongestSubstring solver = new LongestSubstring();

        assertEquals(
                3,
                solver.lengthOfLongestSubstring("abcabcbb")
        );
    }

    @Test
    void findsLongestUniqueSubstringForEmpty() {
        LongestSubstring solver = new LongestSubstring();

        assertEquals(
                0,
                solver.lengthOfLongestSubstring("")
        );
    }

    @Test
    void findsLongestUniqueSubstringForSingle() {
        LongestSubstring solver = new LongestSubstring();

        assertEquals(
                1,
                solver.lengthOfLongestSubstring("a")
        );
    }

    @Test
    void findsLongestUniqueSubstringForAllIdentical() {
        LongestSubstring solver = new LongestSubstring();

        assertEquals(
                1,
                solver.lengthOfLongestSubstring("aaaaa")
        );
    }

    @Test
    void findsLongestUniqueSubstringForAllDistinct() {
        LongestSubstring solver = new LongestSubstring();

        assertEquals(
                5,
                solver.lengthOfLongestSubstring("abcde")
        );
    }

    @Test
    void findsLongestUniqueSubstringTest1() {
        LongestSubstring solver = new LongestSubstring();

        assertEquals(
                2,
                solver.lengthOfLongestSubstring("abba")
        );
    }

    @Test
    void findsLongestUniqueSubstringTest2() {
        LongestSubstring solver = new LongestSubstring();

        assertEquals(
                3,
                solver.lengthOfLongestSubstring("dvdf")
        );
    }

    @Test
    void findsLongestUniqueSubstringTest3() {
        LongestSubstring solver = new LongestSubstring();

        assertEquals(
                3,
                solver.lengthOfLongestSubstring("pwwkew")
        );
    }
}
