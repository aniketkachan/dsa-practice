package com.capitalone;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class SortWordsBasedOnVowelAndConsonantDiffTest {

    private final SortWordsBasedOnVowelAndConsonantDiff solution =
            new SortWordsBasedOnVowelAndConsonantDiff();

    @Test
    void shouldSortByVowelConsonantDifference() {

        String text = "apple banana sky orange cat queue";

        String[] expected = {
                "banana", "orange", "apple",
                "cat", "queue", "sky"
        };

        assertArrayEquals(expected, solution.solution(text));
    }

    @Test
    void shouldSortAlphabeticallyWhenDifferenceIsSame() {

        String text = "dog cat bat apple";

        String[] expected = {
                "apple", "bat", "cat", "dog"
        };

        assertArrayEquals(expected, solution.solution(text));
    }

    @Test
    void shouldRemoveDuplicateWords() {

        String text = "apple banana apple cat banana";

        String[] expected = {
                "banana", "apple", "cat"
        };

        assertArrayEquals(expected, solution.solution(text));
    }

    @Test
    void shouldHandleWordsWithOnlyVowelsOrConsonants() {

        String text = "aeiou sky bcd ae";

        String[] expected = {
                "ae", "bcd", "sky", "aeiou"
        };

        assertArrayEquals(expected, solution.solution(text));
    }

    @Test
    void shouldHandleMultipleSpaces() {

        String text = "  apple   banana    cat  ";

        String[] expected = {
                "banana", "apple", "cat"
        };

        assertArrayEquals(expected, solution.solution(text));
    }

    @Test
    void shouldHandleUppercaseLetters() {

        String text = "APPLE BANANA SKY";

        String[] expected = {
                "BANANA", "APPLE", "SKY"
        };

        assertArrayEquals(expected, solution.solution(text));
    }

    @Test
    void shouldHandleSingleWord() {

        assertArrayEquals(
                new String[]{"apple"},
                solution.solution("apple")
        );
    }

    @Test
    void shouldHandleEmptyString() {

        assertArrayEquals(
                new String[0],
                solution.solution("")
        );
    }

    @Test
    void shouldHandleBlankString() {

        assertArrayEquals(
                new String[0],
                solution.solution("   ")
        );
    }

    @Test
    void shouldHandleAlreadySortedWords() {

        String text = "banana apple sky";

        String[] expected = {
                "banana", "apple", "sky"
        };

        assertArrayEquals(expected, solution.solution(text));
    }

    @Test
    void shouldHandleReverseSortedWords() {

        String text = "sky apple banana";

        String[] expected = {
                "banana", "apple", "sky"
        };

        assertArrayEquals(expected, solution.solution(text));
    }
}