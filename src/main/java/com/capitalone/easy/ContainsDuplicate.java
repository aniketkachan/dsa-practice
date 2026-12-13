package com.capitalone.easy;

import java.util.HashSet;
import java.util.Set;

/*
    Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.
    e.g. Input: nums = [1, 2, 3, 1]     Output: true
    -> Input: nums = [1, 2, 3, 4]   Output: false

 */
public class ContainsDuplicate {

        public boolean containsDuplicate(int[] nums) {
            Set<Integer> seen = new HashSet<>();

            for (int num : nums) {
                if (!seen.add(num)) {
                    return true;
                }
            }

            return false;
        }
}
