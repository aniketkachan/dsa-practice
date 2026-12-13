package com.ARQ.practice;

import java.util.*;

/*
    The 2-Sum problem is a popular algorithmic challenge where the goal is to identify two distinct elements in an array whose sum equals a specific target.

For each value, I check whether its complement has appeared earlier.
The map stores previously visited values and their indices.
If the complement exists, I return those two indices; otherwise, I store the current value.

Complexity: O(n) expected time and O(n) auxiliary space. The straightforward alternative checks every pair in O(n²) time with O(1) auxiliary space.
 */
public class TwoSum {
    public int[] twoSum(int[] numbers, int target){

        Map<Integer, Integer> indexByValue  = new HashMap<>();

        for (int i = 0; i < numbers.length; i++){
            int complement = target - numbers[i];
            if (indexByValue .containsKey(complement)){
                return new int[]{indexByValue.get(complement), i};
            }
            indexByValue .put(numbers[i], i);
        }
        throw new IllegalArgumentException("No valid pair found");
    }
}
