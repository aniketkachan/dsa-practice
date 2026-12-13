package com.zepz.dsa.practice;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LongestSubstringTest {

    private final DSAPractice solution = new DSAPractice();

    @Test
    void testStandardInput() {
        assertEquals(3,
                solution.lengthOfLongestSubstring("abcabcbb"));
    }

    @Test
    void testAllSameCharacters() {
        assertEquals(1,
                solution.lengthOfLongestSubstring("bbbbb"));
    }

    @Test
    void testRepeatedCharactersInMiddle() {
        assertEquals(3,
                solution.lengthOfLongestSubstring("pwwkew"));
    }

    @Test
    void testDuplicateNearBeginning() {
        assertEquals(3,
                solution.lengthOfLongestSubstring("dvdf"));
    }

    @Test
    void testAllUniqueCharacters() {
        assertEquals(6,
                solution.lengthOfLongestSubstring("abcdef"));
    }

    @Test
    void testEmptyString() {
        assertEquals(0,
                solution.lengthOfLongestSubstring(""));
    }

    @Test
    void testSingleCharacter() {
        assertEquals(1,
                solution.lengthOfLongestSubstring("a"));
    }

    @Test
    void testDuplicateAtEnd() {
        assertEquals(6,
                solution.lengthOfLongestSubstring("abcdefa"));
    }

    @Test
    void testRepeatedCharactersWithShrinkingWindow() {
        assertEquals(2,
                solution.lengthOfLongestSubstring("abba"));
    }

    @Test
    void testSpacesAsCharacters() {
        assertEquals(3,
                solution.lengthOfLongestSubstring("a b a"));
    }

    @Test
    void testMixedCaseCharacters() {
        assertEquals(4,
                solution.lengthOfLongestSubstring("aAbB"));
    }
}
