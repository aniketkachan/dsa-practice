package com.capco.prefixsuffix;

/*
    Given an integer array nums, return an array answer such that answer[i] is equal to the product of all elements of nums except nums[i].
    Input	    Expected output
    [1,2,3,4]	[24,12,8,6]

    Requirements
    - No division operation.
    - O(N) time complexity.
    - Input contains at least two elements.
    - Handle negative numbers and zeros.
    - Assume products fit within a 32-bit integer.

    For each index, calculate the product of all elements to its left and the product of all elements to its right.
    The answer is the multiplication of these two products.

    Three separate loops still give us O(N), not O(N³).
    Auxiliary space complexity	O(N)
    The pattern to remember:
    Whenever a problem asks for a calculation involving everything before and after a particular index, consider prefix and suffix computation.
 */
public class ProductOfArrayExceptSelf {

    /*
        Time complexity O(N)
        Auxiliary space complexity	O(1)
     */
    public int[] productExceptSelf(int[] nums) {

        int[] result = new int[nums.length];

        // 1. Store prefix products in result[]
        result[0] = 1;
        for (int i = 1; i < nums.length; i++){
            result[i] = result[i-1] * nums[i-1];
        }

        // 2. Iterate backwards using a suffixProduct variable
        //    and update result[] directly
        // Step 2: Multiply by suffix products
        int suffixProduct = 1;
        for (int i = nums.length-1; i>=0; i--){
            result[i] = result[i] * suffixProduct;
            suffixProduct = suffixProduct * nums[i];
        }
        return result;
    }

    /*
        Three separate loops still give us O(N), not O(N³).
        Auxiliary space complexity	O(N)
     */
    public int[] productExceptSelfONON(int[] nums) {

        int[] result = new int[nums.length];
        int[] leftProduct = new int[nums.length];
        int[] rightProduct = new int[nums.length];

        // 1. Calculate prefix products
        leftProduct[0] = 1;
        for (int i=1; i< nums.length; i++){
            leftProduct[i] = leftProduct[i-1] * nums[i-1];
        }
        // 2. Calculate suffix products
        rightProduct[nums.length-1] = 1;
        for (int i = nums.length-2; i >= 0; i--){
            rightProduct[i] = rightProduct[i+1] *  nums[i+1];
        }
        // 3. Multiply prefix and suffix products
        for (int i=0; i< nums.length; i++){
            result[i] = leftProduct[i] * rightProduct[i];
        }

        return result;
    }
}
