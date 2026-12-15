package com.zepz.dsa.practice;

import java.util.*;

public class DSAPractice {

    public int[] twoSum(int[] nums, int target){
        int[] result = new int[2];
        int n = nums.length;
        boolean foundResult = false;
        //3, 2, 4 6
        for (int i=0; i< n; i++){
            for (int j=i+1; j< n; j++){

                int sum = nums[i] + nums[j];
                if (sum == target){
                    result[0] = i;
                    result[1] = j;
                    foundResult = true;
                    break;
                }
            }
            if (foundResult){
                break;
            }
        }

        return result;
    }

    public int[] twoSumOn(int[] nums, int target){
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i< nums.length; i++){

            int complement = target - nums[i];
            if (map.containsKey(complement)){
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[0];
    }

    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> uniqueTriplets = new HashSet<>();
        List<Integer> combination;
        for (int i = 0; i< nums.length; i++){
            for (int j = i+1; j< nums.length; j++){
                for (int k = j+1; k< nums.length; k++){

                    int sum = nums[i]+nums[j]+nums[k];
                    if (sum == 0){
                        combination = new ArrayList<>();
                        combination.add(nums[i]);
                        combination.add(nums[j]);
                        combination.add(nums[k]);
                        Collections.sort(combination);
                        uniqueTriplets.add(combination);
                    }
                }
            }
        }
        return new ArrayList<>(uniqueTriplets);
    }

    /*
    The 3-Sum problem is a classic algorithmic problem where the objective is to find all unique triplets in an array that sum up to a specific target value, usually zero.
     */
    public List<List<Integer>> threeSumOn2(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {

            if(i > 0 && nums[i] == nums[i-1]){ //skip duplicate fixed value;
                continue;
            }
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right ) {

                long sum = (long) nums[i]
                        + nums[left]
                        + nums[right];

                if (sum == 0){
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    left++;
                    right--;

                    // Skip duplicate left values
                    while (left < right &&
                            nums[left] == nums[left - 1]) {
                        left++;
                    }

                    // Skip duplicate right values
                    while (left < right &&
                            nums[right] == nums[right + 1]) {
                        right--;
                    }

                }else if (sum < 0){
                    left++;
                }else {
                    right--;
                }
            }

        }
        return result;
    }

    public int lengthOfLongestSubstring(String s) {

        Set<Character> chars = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char current = s.charAt(right);

            // Step 1:
            // While current already exists in the set,
            // remove the character at left
            // and increment left.
            while (chars.contains(current)) {
                chars.remove(s.charAt(left));
                left++;
            }

            // Step 2:
            // Add current to the set.
            chars.add(current);

            // Step 3:
            // Calculate the current window length
            // and update maxLength.
            maxLength = Math.max(maxLength, right-left +1);
        }

        return maxLength;
    }


    public int[][] merge(int[][] intervals) {

        if (intervals.length == 0) {
            return new int[0][];
        }

        // Step 1: Sort intervals by start time
        Arrays.sort(intervals,
                (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();

        // Step 2: Add the first interval
        merged.add(intervals[0]);

        for (int i = 1; i < intervals.length; i++) {

            int[] current = intervals[i];

            // Step 3: Get the last merged interval
            int[] lastMerged = merged.get(merged.size()-1);

            // Step 4: Check whether they overlap
            if (current[0]<=lastMerged[1]){
                int max = Math.max(current[1], lastMerged[1]);
                lastMerged[1]= max;
            }else{
                merged.add(current);
            }

            // Step 5:
            // If overlapping, update the end using Math.max()
            // Otherwise, add current to merged
        }

        // Step 6: Convert List<int[]> to int[][]
        return merged.toArray(new int[0][]);
    }

    public int[] maxSlidingWindow(int[] nums, int k) {

        List<Integer> results = new ArrayList<>();

        // TODO 1: Fix the outer loop boundary
        for (int i = 0; i < nums.length-k+1; i++) {

            int left = i;
            int right = left + k;

            // TODO 2: Initialise max correctly
            int max = nums[left];

            while (left < right) {
                max = Math.max(max, nums[left]);
                left++;
            }

            results.add(max);
        }

        return results.stream().mapToInt(n -> n).toArray();
    }

    public int[] maxSlidingWindowOn(int[] nums, int k) {
        Deque<Integer> deque = new ArrayDeque<>();
        List<Integer> results = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {

            // Rule 1: Remove expired indices
            while (!deque.isEmpty() &&
                    deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }

            // Rule 2: Remove smaller elements
            while (!deque.isEmpty() &&
                    nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }

            // Rule 3: Add current index
            deque.offerLast(i);

            // Rule 4: Record maximum for a complete window

        }

        return  new int[]{};

    }

    /*
        Given an integer array nums, find the contiguous subarray that has the largest sum and return that sum.
        The subarray must contain at least one element.

        Kadane's Algorithm

        Constraints
- 1 <= nums.length <= 100,000
- -10,000 <= nums[i] <= 10,000
- Both positive and negative numbers are allowed.
- The subarray must be contiguous.
- Return the maximum sum, not the subarray itself

        - Time complexity: O(n)
        - Auxiliary space: O(1)
     */
    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];

        for (int i = 1; i < nums.length ; i++){

            currentSum = Math.max(nums[i], ( currentSum+nums[i] ) );
            maxSum = Math.max(currentSum, maxSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] num = {3, 3};
        DSAPractice dsaPractice = new DSAPractice();
        //System.out.println(Arrays.toString(dsaPractice.twoSum(num, 6)));;

       // num = new int[]{-1, 0, 1, 2, -1, -4};
        num = new int[]{-2, 0, 0, 0, 2, 2}; //dup check
        //System.out.println(dsaPractice.threeSum(num));
        //System.out.println(dsaPractice.threeSumOn2(num));

        String s = "abcabcbb";  //3  bbbbb - 1 abba - 2
        //System.out.println(dsaPractice.lengthOfLongestSubstring(s));;

        int[][] abc = {{1,3},{2,6},{8,10}, {15,18}};
        //int[][] merge = dsaPractice.merge(abc);
        //System.out.println(Arrays.deepToString(merge));

        int[] nums =  {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(dsaPractice.maxSubArray(nums));




    }
}
