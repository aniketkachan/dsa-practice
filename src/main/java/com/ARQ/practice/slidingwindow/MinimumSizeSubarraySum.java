package com.ARQ.practice.slidingwindow;

/*
    Given positive integers and a positive target, return the length of the shortest contiguous subarray whose sum is at least the target.
    Return 0 if none exists.
    Example: target = 7 numbers = [2,3,1,2,4,3]     Answer: 2, from [4,3]

    Complexity: O(n) time and O(1) auxiliary space. Despite the nested loops, each element enters and leaves the window at most once.
    Interview explanation: I expand the window from the right, adding to its sum. Whenever the sum reaches the target,
    I record the length and shrink from the left to look for a shorter valid window. This works because all numbers are positive.

    This sliding-window rule relies on positive numbers: expanding increases the sum and shrinking decreases it.
    Negative numbers break that property, so the algorithm can miss valid windows.
 */
public class MinimumSizeSubarraySum {
    public int minSubArrayLen(int target, int[] numbers){
        int left = 0;
        long sum = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right< numbers.length; right++){
            sum = sum + numbers[right];

            while (sum >= target){
                minLength = Math.min(minLength, right-left+1);
                sum = sum - numbers[left];
                left++;
            }
        }
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}
