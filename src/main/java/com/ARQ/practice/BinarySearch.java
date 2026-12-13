package com.ARQ.practice;

/*
Binary search takes O(log n) time because each iteration halves the search range, and O(1) auxiliary space because this implementation is iterative.
The key rule: if the target exists, it stays inside [left, right]. Every unsuccessful comparison makes that range smaller.
 */
public class BinarySearch {

    public int search(int[] numbers, int target){

        if (numbers == null || numbers.length==0){
            return -1;
        }

        int left = 0;
        int right = numbers.length-1;

        while (left <= right){

            int middleIndex = left + (right - left)/2;
            if (numbers[middleIndex]== target){
                return middleIndex;
            } else if (target > numbers[middleIndex]){ //1,3  t 3
                left = middleIndex+1;
            }else { //1,3  t 3
                right = middleIndex-1;
            }
        }
        return -1;
    }
}
