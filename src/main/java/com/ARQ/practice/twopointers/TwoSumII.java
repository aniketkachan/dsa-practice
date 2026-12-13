package com.ARQ.practice.twopointers;

import java.util.ArrayList;
import java.util.List;

/*
    Given an array sorted in ascending order, return the 1-based positions of two numbers whose sum equals the target.
    You cannot use the same element twice.

    e.g. [2, 7, 11, 15], target 9 → [1, 2]
        [2, 3, 4],     target 6 → [1, 3]
        [-1, 0],       target -1 → [1, 2]

    You now have the three rules:
    - Sum too small → left++.
    - Sum too large → right--.
    - Sum equals target → return the two 1-based positions.

    Complexity: O(n) time and O(1) auxiliary space.
    Interview explanation:
    Because the array is sorted, a sum that is too small lets me discard the current left value;
    even pairing it with the largest remaining value was insufficient.
    Likewise, a sum that is too large lets me discard the current right value. Each iteration moves one pointer inward.
 */
public class TwoSumII {

    public int[] twoSum(int[] numbers, int target){
        int left = 0;
        int right = numbers.length-1;
        while(left < right){

            long sum = (long)numbers[left] + numbers[right];
            if (sum == target){
                return new int[]{left+1, right+1};
            }else if (sum < target){
                left++;
            }else{
                right--;
            }
        }
        throw new IllegalArgumentException("Valid pair doesn't exist.");
    }
}
