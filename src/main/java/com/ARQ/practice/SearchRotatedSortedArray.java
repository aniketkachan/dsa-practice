package com.ARQ.practice;

/*
    Find the target’s index, or return -1 if absent.
    e.g.
    Sorted:  [0, 1, 2, 4, 5, 6, 7]
    Rotated: [4, 5, 6, 7, 0, 1, 2]

    The key idea: after choosing the middle, at least one half is sorted. Identify that half, then decide whether its value range contains the target.

    I use a modified binary search. After checking the middle element, I identify which half is sorted.
    I compare the target with that half’s endpoints to decide whether to search there or discard it.
    Each iteration eliminates roughly half the remaining elements.
    If the boundaries cross, the target is absent

    Complexity: O(log n) time and O(1) auxiliary space.
 */
public class SearchRotatedSortedArray {

    public int search(int[] numbers, int target){

        int left = 0;
        int right = numbers.length -1;

        while (left <= right) {

            int mid = left + (right - left)/2;

            if (target == numbers[mid]){
                return mid;
            }
            if (numbers[left] <= numbers[mid]){
                //left is sorted
                if (target >= numbers[left]
                        && target < numbers[mid]){
                    right = mid - 1;
                }else {
                    left = mid + 1;
                }
            }else {
                //right is sorted
                if (target <= numbers[right] && target > numbers[mid] ){
                    left = mid + 1;
                }else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}
