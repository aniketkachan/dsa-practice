package com.capitalone.easy;

import java.util.Arrays;

/*
    Given two strings s and t, return true if t is an anagram of s, and false otherwise.
    An anagram is a word formed by rearranging the letters of another word, using all the original letters exactly once.

    Input: s = "anagram", t = "nagaram"
Output: true

    Input: s = "rat", t = "car"
Output: false
 */
public class ValidAnagram {

    /*
        Two frequency arrays with charAt()	Time - O(n)     Space - O(1)
     */
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }
        int[] frequency = new int[26];
        int[] targetfrequency = new int[26];

        for (int i=0; i< s.length(); i++){
            frequency[s.charAt(i)-'a']++;
        }

        for (int i=0; i< t.length(); i++){
            targetfrequency[t.charAt(i)-'a']++;
        }

        return Arrays.equals(frequency, targetfrequency);
    }

    /*
        Two frequency arrays with charAt()	Time - O(n log n)     Space - O(n)
     */
    public boolean isAnagramOnlogn(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }
        char[] chars = s.toCharArray();
        Arrays.sort(chars);

        char[] targetArray = t.toCharArray();
        Arrays.sort(targetArray);

        return Arrays.equals(chars, targetArray);
    }
}
