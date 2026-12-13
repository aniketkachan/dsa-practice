package com.capitalone.easy;

import java.util.Arrays;

/*
    Two pointer

    Given an integer array nums, move all 0s to the end of the array while maintaining the relative order of the non-zero elements.
    You must do this in-place without making a copy of the array.

    e.g. Input:  nums = [0, 1, 0, 3, 12]        Output: [1, 3, 12, 0, 0]
    Input:  nums = [4, 0, 5, 0, 0, 2]           Output: [4, 5, 2, 0, 0, 0]

    Two Pointers — Read and Write pointers
    Pointer	        Responsibility
    i	            Read each element
    insertPosition	Write the next valid element

Time complexity	O(n)
Auxiliary space complexity	O(1)
 */
public class MoveZeroes {

    public void moveZeroes(int[] nums) {

        // Move non-zero elements to the beginning
        int insertPosition = 0;
        for (int i=0; i<= nums.length-1; i++){

            if (nums[i] != 0 ){
                nums[insertPosition] = nums[i];
                insertPosition ++;
            }
        }
        // Fill remaining positions with zeroes
        for (int i = insertPosition; i <= nums.length-1; i++){
            nums[i] = 0;
        }
    }

}
