package com.capitalone;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/*
    Pattern: String Manipulation + Custom Comparator
    Difficulty: Easy–Medium

    - Calculate the absolute difference between the number of vowels and consonants in each word.
- Sort words by this difference in ascending order.
- If two words have the same difference, sort them alphabetically.
- Words contain only English alphabetic characters.

    e.g String text = "apple banana sky orange cat queue apple";
    Output - ["banana", "orange", "apple", "cat", "queue", "sky"]
 */
public class SortWordsBasedOnVowelAndConsonantDiff {

    String[] solution(String text) {

        if (text.isBlank()) {
            return new String[0];
        }

        String[] words = text.trim().split("\\s+");

        Map<String, Integer> map = new HashMap<>();

        // Step 1: Calculate difference
        for (String word : words) {
            map.computeIfAbsent(word, this::calculateDifference);
        }

        // Step 2: Create PriorityQueue with custom comparator
        PriorityQueue<String> queue = new PriorityQueue<>(
                (a, b) -> {
                    int diff = Integer.compare(map.get(a), map.get(b));

                    if (diff == 0) {
                        return a.compareTo(b);
                    }

                    return diff;
                }
        );

        // Step 3: Add unique words to queue
        queue.addAll(map.keySet()); //If need to preserve the duplicate then add list

        // Step 4: Extract words in sorted order
        String[] result = new String[queue.size()];

        int index = 0;

        while (!queue.isEmpty()) {
            result[index++] = queue.poll();
        }

        return result;
    }

    int calculateDifference(String word) {

        int vowels = 0;

        for (char ch : word.toCharArray()) {
            if ("aeiouAEIOU".indexOf(ch) >= 0) {
                vowels++;
            }
        }

        int consonants = word.length() - vowels;

        return Math.abs(vowels - consonants);
    }
}
