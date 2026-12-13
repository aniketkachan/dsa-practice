package com.capitalone;

import java.util.Arrays;

/*
Dynamic Programming (DP)
Given an integer array nums, return the length of the longest strictly increasing subsequence.
A subsequence does not need to contain contiguous elements, but the original relative order must be preserved.
e.g. Input: nums = [10,9,2,5,3,7,101,18]
Output: 4 (2, 3, 7, 101)

2) Input: nums = [0,1,0,3,2,3]
Output: 4 Subsequence: [0,1,2,3]

Memory trick: Initialise to 1 → Look backwards → Extend smaller elements → Keep maximum.

Key concept to remember
Dynamic Programming generally involves three things:
- State: What does dp[i] represent?
- Base case: What is the initial value?
- Transition: How can we calculate the current state using previous states?

Complexity
Parameter	Complexity
Time complexity	O(n²)
Auxiliary space	O(n)
Algorithm	Dynamic Programming

 */
public class LongestIncreasingSubsequence {

    public int lengthOfLIS(int[] nums) {

        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);

        int maxLength = 1;

        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {

                // Can the current element extend
                // a previous increasing subsequence?
                if (nums[i] > nums[j]) {                //Remember that dp[j] already contains the length of the longest increasing subsequence ending at index j.
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }

            // Update maxLength
            maxLength = Math.max(maxLength, dp[i]);
        }

        return maxLength;
    }
}
