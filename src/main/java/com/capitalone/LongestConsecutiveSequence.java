package com.capitalone;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    /*
        Given an unsorted array of integers nums, return the length of the longest sequence of consecutive integers.
        The elements do not need to be adjacent in the original array.
        You must implement an algorithm that runs in O(n) time.

        e.g Input: nums = [100, 4, 200, 1, 3, 2]    Output: 4
            Explanation: The longest consecutive sequence   is [1, 2, 3, 4].

            Input: nums = [0, 3, 7, 2, 5, 8, 4, 6, 0, 1]    Output: 9
            Explanation: [0, 1, 2, 3, 4, 5, 6, 7, 8]

    Why is this O(n) despite nested loops?
    Because we only traverse a sequence from its starting element.
    We don't repeatedly traverse the same sequence from every number.

    Memory trick: HashSet → No predecessor → Extend successors → Track maximum
     */
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int maxLength = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {   //Identify the beginning of a sequence

                // Initialise current number and length
                int current = num;
                int currentLength = 1;
                // Extend the sequence using while loop
                while (set.contains(current + 1)) {
                    // Extend the sequence
                    currentLength++;
                    current = current+1;
                }

                // Update maxLength
                maxLength = Math.max(maxLength, currentLength);
            }
        }

        return maxLength;
    }
}
