package com.capco;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class WordFrequencyCounterTest {

    private WordFrequencyCounter counter;

    @BeforeEach
    void setUp() {
        counter = new WordFrequencyCounter();
    }

    @Test
    void shouldCountRepeatedWords() {

        // Arrange
        String input = "Java Spring Java";
        Map<String, Long> expected = Map.of(
                "spring", 1L,
                "java", 2L
                );
        //Act
        Map<String, Long> actual =
                counter.countWords(input);
        //Assert
        assertEquals(expected, actual);
    }

    @Test
    void shouldIgnoreCase() {

        Map<String, Long> expected = Map.of(
                "java", 3L
        );

        assertEquals(expected,
                counter.countWords("Java java JAVA"));
    }

    @Test
    void shouldIgnorePunctuation() {

        Map<String, Long> expected = Map.of(
                "hello", 2L,
                "world", 1L
        );

        assertEquals(expected,
                counter.countWords("Hello, world! Hello."));
    }

    @Test
    void shouldHandleMultipleSpaces() {

        Map<String, Long> expected = Map.of(
                "java", 1L,
                "spring", 1L
        );

        assertEquals(expected,
                counter.countWords("Java    Spring"));
    }

    @Test
    void shouldHandleTabsAndNewlines() {

        Map<String, Long> expected = Map.of(
                "java", 2L,
                "spring", 1L
        );

        assertEquals(expected,
                counter.countWords("Java\nSpring\tJava"));
    }

    @Test
    void shouldReturnEmptyMapForNullInput() {
        assertEquals(Map.of(), counter.countWords(null));
    }

    @Test
    void shouldReturnEmptyMapForEmptyInput() {
        assertEquals(Map.of(), counter.countWords(""));
    }

    @Test
    void shouldReturnEmptyMapForBlankInput() {
        assertEquals(Map.of(), counter.countWords("   "));
    }

    @Test
    void shouldReturnEmptyMapForPunctuationOnly() {
        assertEquals(Map.of(), counter.countWords("!!!..."));
    }

    @Test
    void shouldTreatPunctuationAsWordSeparator() {

        Map<String, Long> expected = Map.of(
                "java", 1L,
                "spring", 1L
        );

        assertEquals(expected,
                counter.countWords("Java,Spring"));
    }

    @Test
    void shouldPreserveInsertionOrder() {

        Map<String, Long> actual = counter.countWords(
                "Spring Java Kafka Java Spring AWS");

        assertEquals(
                List.of("spring", "java", "kafka", "aws"),
                new ArrayList<>(actual.keySet())
        );
    }

    @Test
    void shouldSortByFrequencyAndAlphabetically() {

        Map<String, Long> input = Map.of(
                "java", 3L,
                "spring", 2L,
                "kafka", 1L,
                "aws", 1L
        );

        Map<String, Long> actual =
                counter.sortByFrequency(input);

        assertEquals(input, actual);    //The first assertion verifies the mappings,

        assertEquals(                                       //the second assertion verifies the ordering.
                List.of("java", "spring", "aws", "kafka"),
                new ArrayList<>(actual.keySet())
        );
    }

    @Test
    void shouldReturnTopThreeFrequentWords() {

        Map<String, Long> input = Map.of(
                "java", 5L,
                "spring", 3L,
                "kafka", 4L,
                "aws", 2L,
                "docker", 3L,
                "redis", 1L
        );

        Map<String, Long> actual =
                counter.topKFrequentWords(input, 3);

        assertEquals(
                Map.of("java", 5L, "kafka", 4L, "docker", 3L),
                actual
        );

        assertEquals(
                List.of("java", "kafka", "docker"),
                new ArrayList<>(actual.keySet())
        );
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -10})
    void shouldReturnEmptyMapForInvalidK(int k) {

        Map<String, Long> input = Map.of("java", 5L);

        assertTrue(
                counter.topKFrequentWords(input, k).isEmpty()
        );
    }

    @Test
    void shouldReturnAllWordsWhenKExceedsMapSize() {

        Map<String, Long> input = Map.of(
                "java", 5L,
                "kafka", 4L
        );

        Map<String, Long> actual =
                counter.topKFrequentWords(input, 10);

        assertEquals(input, actual);

        assertEquals(
                List.of("java", "kafka"),
                new ArrayList<>(actual.keySet())
        );
    }
}