package com.ARQ.practice;

import java.util.*;

/*
    take a list of strings and cluster together all words that are anagrams of one another.
    Example • Input: ["eat", "tea", "tan", "ate", "nat", "bat"]
    • Output: [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]] (order of groups and items may vary)

    Assume:
    - N = total number of words.
    - M = maximum length of each word.
    Overall expected time complexity: O(N × M log M), using the conventional sorting complexity bound.
    Overall space complexity: O(N × M).


 */
public class GroupAnagrams {

    /*
        Time complexity: O(N * M)
        Space complexity: O(N)
     */
    public List<List<String>> groupAnagrams(String[] words) {

        Map<String, List<String>> groupMap = new HashMap<>();

        // Iterate over words
        for (String word: words){
            // Create a frequency array of size 26
            int[] frequency = new int[26];
            for (int i = 0; i< word.length(); i++){ // Count character occurrences
                frequency[word.charAt(i) - 'a']++;
            }
            String key = Arrays.toString(frequency);    // // Generate a String key from the frequency array

            groupMap.computeIfAbsent( key, k -> new ArrayList<>() ).add(word);  // Group words using computeIfAbsent()
        }
        return new ArrayList<>(groupMap.values());
    }

    /*
        With time complexity: O(N × M log M)
        space complexity: O(N × M)
     */
    public List<List<String>> groupAnagramsONMlogM(String[] words){
        Map<String, List<String>> groupMap = new HashMap<>();
        for (String anagram: words){

            char[] charArray = anagram.toCharArray();
            Arrays.sort(charArray);
            String key = new String (charArray);

            /*if (groupMap.containsKey(key)){
                groupMap.get(key).add(anagram);
            }else {
                List<String> groupList = new ArrayList<>();
                groupList.add(anagram);
                groupMap.put(key, groupList);
            }*/
            //Remember this pattern for grouping problems. Just as merge() is useful for frequency counters, computeIfAbsent() is useful for grouping elements.
            groupMap.computeIfAbsent(
                    key, k -> new ArrayList<>()
            ).add(anagram);

        }

        return new ArrayList<>(groupMap.values());
    }
}
