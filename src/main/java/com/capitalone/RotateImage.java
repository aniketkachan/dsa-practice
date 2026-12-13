package com.capitalone;

/*
    Given an n × n 2D matrix representing an image, rotate the image by 90 degrees clockwise.
    You must rotate the matrix in-place, without allocating another 2D matrix.

    Input:  [[1,2,3],   [ (0,0), (0,1), (0,2) ]
         [4,5,6],       [ (1,0), (1,1), (1,2) ]
         [7,8,9]]       [ (2,0), (2,1), (2,2) ]
Output: [[7,4,1],       [ (2,0), (0,1), (0,2) ]
         [8,5,2],
         [9,6,3]]

     Constraints
- The matrix is square.
- 1 ≤ n ≤ 20.
- -1000 ≤ matrix[i][j] ≤ 1000.
- In-place modification is mandatory.

Complexity
Operation	Time complexity
Transpose	        O(n²)
Reverse all rows	O(n²)
Overall time	    O(n²)
Auxiliary space	    O(1)

Memory trick: Clockwise = Transpose + Row reversal.
 */
public class RotateImage {

    public void rotate(int[][] matrix) {

        int n = matrix.length;

        // Step 1: Transpose the matrix
        // Use two nested for loops and swap elements
        for (int i = 0; i< n; i++){
            for (int j=i+1; j<n; j++){
                int a = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = a;
            }
        }

        // Step 2: Reverse each row
        // Use left and right pointers
        for (int i = 0; i < n; i++) {

            int left = 0;
            int right = n - 1;

            while (left < right) {

                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;

                left++;
                right--;
            }
        }


    }
}
