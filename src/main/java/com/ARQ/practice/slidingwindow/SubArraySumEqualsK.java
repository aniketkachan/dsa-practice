package com.ARQ.practice.slidingwindow;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/*
    This introduces prefix sums with a hash map, and unlike our last problem, it supports negative numbers.
    Given an integer array, return the number of contiguous subarrays whose sum equals k.
    Examples -
    | Numbers   | `k` | Answer |
    | `[1,1,1]` | `2` | `2` |
    | `[1,2,3]` | `3` | `2` |
    | `[1,-1,1]` | `1` | `3` |
    | `[]` | `0` | `0` |

    For [1,2,3], the two matching subarrays are [1,2] and [3].

    For our exercise:
    - Input is non-null; empty input is allowed.
    - Positive numbers, negative numbers and zeros are allowed.
    - Count only non-empty subarrays.
    - Use long for running sums; assume the answer fits in an int.

    numbers:       [2, 3, 1]
    running sums: 0 → 2 → 5 → 6
    To find the sum of [3,1]:
    Sum through the end       = 6
    Sum before this subarray  = 2
    Subarray sum = 6 − 2 = 4

    The general rule is:
    subarray sum = current running sum − an earlier running sum
    We want that difference to equal k, so:
    earlier running sum = current running sum − k

    Key formula to remember
    {Current prefix sum} - {Previous prefix sum} = k
    Rearranging -
    {Previous prefix sum} = {Current prefix sum} - k

    Complexity: O(n) expected time for hash-map operations and O(n) auxiliary space for distinct prefix sums.

 */
public class SubArraySumEqualsK {

    public int subarraySum(int[] numbers, int k){

        Map<Long, Integer> frequencies = new HashMap<>();   //running sum → how many times we’ve seen it
        /*  That initial 0 represents the sum before any elements. It lets us count subarrays starting at index 0.
            For example, with [2,3] and k = 5*/
        frequencies.put(0L, 1);
        long runningSum = 0;
        int count = 0;

        for (int number : numbers) {
            runningSum += number;

            // Count subarrays ending here whose sum equals k.
            count += frequencies.getOrDefault(runningSum - k, 0);

            // Add the number of matching earlier running sums.
            int frequency = frequencies.getOrDefault(runningSum, 0);
            // Record this running sum.
            frequencies.put(runningSum, frequency +1);
        }
        return count;
    }


}
