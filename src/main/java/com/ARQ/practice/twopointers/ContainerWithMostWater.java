package com.ARQ.practice.twopointers;

/*
    Given an array of non-negative heights, choose two positions that hold the most water between them.
    The area is: distance between positions × smaller of the two heights
    Example: heights = [1,8,6,2,5,4,8,3,7]
    Choosing indices 1 and 8 gives: width  = 8 - 1 = 7 | height = min(8, 7) = 7  | area   = 7 × 7 = 49

    int area = (right - left) * Math.min(heights[left], heights[right]);

    Complexity: O(n) time, because each iteration moves one pointer inward; O(1) auxiliary space.
    Interview explanation: I start with the widest pair. The shorter boundary limits the water height.
    Keeping that boundary while reducing the width cannot improve the area, so I move the shorter side to look for a taller boundary.
    I track the largest area until the pointers meet.
 */
public class ContainerWithMostWater {

    public int maxArea(int[] heights){

        int maxArea=0;
        int left = 0;
        int right = heights.length-1;
        while (left < right){

            int currentArea = (right - left) * Math.min(heights[left], heights[right]);
            maxArea = Math.max(currentArea, maxArea);
            //System.out.println("MaxArea: "+ maxArea+" Left: "+left+" right: "+right);
            if (heights[left] <= heights[right]){
                left++;
            }else {
                right--;
            }
        }
        return maxArea;
    }
}
