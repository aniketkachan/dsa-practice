package com.ARQ.practice;

import java.util.*;

/*
    Longest Substring Without Repeating Characters
I expand the window from the right.
If the new character already exists in the window, I remove characters from the left until the duplicate is gone.
Then I add the character and update the maximum length.
Each character enters and leaves the window at most once, so the expected time is O(n).

Moving a boundary must also update the data structure that represents the window.

    Overall space complexity O(min(N, A))    Here, A is the size of the character set.
 */
public class LongestSubstring {

    public int lengthOfLongestSubstring(String input){

        Set<Character> chars = new HashSet<>();
        int maxLength = 0;
        int left = 0;
        for (int right = 0; right < input.length(); right++){

            char current = input.charAt(right);

            while (chars.contains(current)){
                chars.remove(input.charAt(left));   // set should keep the characters of current window.
                left ++;
            }
            chars.add(current);

            maxLength = Math.max(maxLength, right - left + 1);
        }
        System.out.println("maxLength: "+maxLength+" DataStructure Length: "+chars.size());
        return maxLength;
    }

    public int lengthOfLongestSubstringAlternateSolution(String input) {

        Map<Character, Integer> lastSeen = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < input.length(); right++) {

            char current = input.charAt(right);

            if (lastSeen.containsKey(current)) {
                left = Math.max(left, lastSeen.get(current) + 1);
            }

            lastSeen.put(current, right);

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
