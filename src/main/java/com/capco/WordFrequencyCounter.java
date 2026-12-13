package com.capco;

import java.util.*;
import java.util.stream.Collectors;

/*
    Given a paragraph of text, implement a Java method that calculates the frequency of each word.
    e.g. Java is great. Java is powerful!
    java        = 3
    is          = 2
    great       = 1
    powerful    = 1

    Overall time complexity: O(N) expected.
    Overall auxiliary space complexity: O(N), because splitting creates an array of words and associated strings.

 */
public class WordFrequencyCounter {

    /*
    With stream
     */
    public Map<String, Long> countWords(String paragraph) {

        Map<String, Long> wordCountMap = new HashMap<>();
        if (paragraph == null || paragraph.isBlank()) {
            return wordCountMap;
        }
        wordCountMap = Arrays.stream(
                paragraph.toLowerCase(Locale.ROOT).split(
                        "[^a-z]+"
                )
        ).filter(
                e -> !e.isEmpty()
        ).collect(Collectors.groupingBy( s -> s, LinkedHashMap::new, Collectors.counting() ) );
       return wordCountMap;
    }

    /*
        Sort words by frequency
        Requirements
        - Sort by frequency in descending order.
        - If two words have the same frequency, sort them alphabetically.
        - Preserve the resulting sorted order in the returned map.
        - Use Java Streams.
     */
    public Map<String, Long> sortByFrequency(
            Map<String, Long> wordCountMap) {

        return wordCountMap.entrySet()
                .stream()
                .sorted(
                (a, b) -> {
                    int compare = b.getValue().compareTo(a.getValue());
                    if (compare != 0) {
                        return compare;
                    }
                    return a.getKey().compareTo(b.getKey());
                }
        ).collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (existing, replacement) -> existing,        //Merge function for duplicate keys
                        LinkedHashMap::new)
        );
    }

    /*
        Sort words by frequency
        Requirements
        - Sort by frequency in descending order.
        - If two words have the same frequency, sort them alphabetically.
        - Preserve the resulting sorted order in the returned map.
        - Use Java Streams.

        Sort entries	O(K log K)
        Overall time complexity	O(K log K)
        Overall space complexity	O(K)

     */
    public Map<String, Long> sortByFrequencyV2(
            Map<String, Long> wordCountMap) {

        return wordCountMap.entrySet()
                .stream()
                .sorted(
                        Map.Entry.<String, Long>comparingByValue()
                                .reversed()
                                .thenComparing(Map.Entry.comparingByKey())
                ).collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (existing, replacement) -> existing,        //Merge function for duplicate keys
                        LinkedHashMap::new)
                );
    }

    /*
        Instead of returning all words sorted by frequency, I now want only the top K most frequently occurring words.
        Requirements
        - Return at most k entries.
        - Sort by frequency in descending order.
        - Break ties alphabetically.
        - Preserve the resulting order.
        - Return an empty map if k is zero or negative.
        - If k exceeds the number of unique words, return all entries in sorted order.

        Operation	            Complexity
        Iterate over entries	O(N)
        Sort all entries	    O(N log N)
        Overall time complexity	O(N log N)
        Overall auxiliary space	O(N)
     */
    public Map<String, Long> topKFrequentWordsUsingSort(
            Map<String, Long> wordCountMap, int k) {

        return wordCountMap.entrySet().stream().sorted(
                Map.Entry.<String, Long>comparingByValue()
                        .reversed()
                        .thenComparing(Map.Entry.comparingByKey())
        ).limit(k)
                .collect(
                Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                )
        );
    }

    /*
    without stream
     */
    public Map<String, Long> countWordsOn(String paragraph) {

        Map<String, Long> wordCountMap = new HashMap<>();

        if (paragraph == null || paragraph.isBlank()) {
            return wordCountMap;
        }

        String[] words = paragraph
                .toLowerCase(Locale.ROOT)
                .split("[^a-z]+");

        for (String word : words) {

            if (!word.isEmpty()) {
                wordCountMap.merge(word, 1L, Long::sum);
            }
        }

        return wordCountMap;
    }

    /*
    PriorityQueue
    We use a min-heap because we want quick access to the weakest candidate among our retained top K elements.
    If we used a max-heap, the head would be the most frequent word. Removing it would discard one of our best candidates.
    Insert every entry and remove the weakest
        offer() inserts the new entry.
        poll() removes the weakest entry.
        The queue temporarily grows to K + 1 before returning to K.

    Assuming N is the number of unique words and K is the requested number, with 2 ≤ K ≤ N:
    Operation	                Complexity
    Iterate through the map	    O(N)
    Insert into heap	        O(log K) per insertion
    Remove from heap	        O(log K) per removal
    Extract final K entries	    O(K log K)
    Overall time complexity	    O(N log K)
    Overall space complexity	O(K)

     */
    public Map<String, Long> topKFrequentWords(
            Map<String, Long> wordCountMap, int k) {

        // 1. Handle boundary conditions
        if (wordCountMap == null || wordCountMap.isEmpty() || k <= 0) {
            return new LinkedHashMap<>();
        }
        // 2. Create a min-heap with a comparator
        PriorityQueue<Map.Entry<String, Long>> queue = new PriorityQueue<>(
                (a, b) -> {

                    int compare = a.getValue().compareTo(b.getValue());
                    if (compare != 0){
                        return compare;
                    }

                    return b.getKey().compareTo(a.getKey());
                }
        );

        // 3. Iterate and maintain the top K entries
        for (Map.Entry<String, Long> entry: wordCountMap.entrySet()){
            queue.offer(entry);

            if (queue.size() > k){
                queue.poll();
            }
        }

        // 4. Return the entries in the required order
        List<Map.Entry<String, Long>> entries = new ArrayList<>();

        while (!queue.isEmpty()) {
            entries.add(queue.poll());
        }
        Collections.reverse(entries);
        Map<String, Long> result = new LinkedHashMap<>();

        for (Map.Entry<String, Long> entry : entries) {
            result.put(entry.getKey(), entry.getValue());
        }

        return result;

    }
}
