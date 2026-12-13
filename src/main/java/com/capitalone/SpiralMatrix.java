package com.capitalone;

import java.util.ArrayList;
import java.util.List;

/*
    Given an m × n matrix, return all its elements in clockwise spiral order.
    this matrix does not necessarily need to be square.
    e.g. Input:  [  [1,2,3],
                    [4,5,6],
                    [7,8,9]]
        Output: [1,2,3,6,9,8,7,4,5]

    Single row - Input:  [[1,2,3,4]] Output: [1,2,3,4]
    Single column - Input:  [[1],
                             [2],
                             [3]]
                    Output: [1,2,3]
     Constraints
- 1 ≤ m, n ≤ 10
- -100 ≤ matrix[i][j] ≤ 100
- Every element must appear exactly once in the output.

    //Memory trick
    Right → Down → Left → Up → Shrink → Repeat.
    Right → Down → Left → Up. Shrink each boundary immediately after traversing it.
This is the most important table to remember for the assessment.
Direction	Matrix access	Loop direction	Update
→ Right	    matrix[top][i]	left to right	top++
↓ Down	    matrix[i][right]	top to bottom	right--
← Left	    matrix[bottom][i]	right to left	bottom--
↑ Up	    matrix[i][left]	bottom to top	left++


    Parameter	Complexity
    Time complexity	O(m × n)
    Auxiliary space	O(1) excluding output
    Output space	O(m × n)
    Algorithm pattern	Matrix boundary traversal

    Although we have four loops inside a while loop, each matrix element is visited exactly once.

 */
public class SpiralMatrix {

    /*
        The easiest approach to Spiral Matrix is to maintain four boundaries and gradually shrink them as you traverse the matrix.
     */
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> result = new ArrayList<>();

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {

            // 1. Left to Right
            for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }
            top++;

            // 2. Top to Bottom
            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--;

            // 3. Right to Left (check boundary)
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }

            // 4. Bottom to Top (check boundary)
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }

        return result;
    }
}
