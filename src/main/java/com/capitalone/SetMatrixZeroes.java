package com.capitalone;

/*
    Given an m × n integer matrix, if an element is 0, set its entire row and column to zero.
    You must modify the matrix in-place.
    e.g. Input:  [[1,1,1],
                 [1,0,1],
                 [1,1,1]]
        Output: [[1,0,1],
                 [0,0,0],
                 [1,0,1]]
    Multiple zeroes - Input:  [  [0,1,2,0],
                                 [3,4,5,2],
                                 [1,3,1,5]]

                        Output: [[0,0,0,0],
                                 [0,4,5,0],
                                 [0,3,1,0]]
    No Zeros-
    Input:  [[1,2],
             [3,4]]
    Output: [[1,2],
             [3,4]]

Constraints
- 1 ≤ m, n ≤ 200
- Matrix values are within the signed 32-bit integer range.
- The matrix is not necessarily square.
- Modify the original matrix in-place.

Memory trick: Identify → Mark → Apply.

Operation	Complexity
Identify original zeroes	O(m × n)
Apply zeroes	O(m × n)
Overall time	O(m × n)
Auxiliary space	O(m + n)
In-place modification	Yes

 */
public class SetMatrixZeroes {

    public void setZeroes(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        boolean[] rows = new boolean[m];
        boolean[] cols = new boolean[n];

        // Step 1: Identify which rows and columns
        // contain original zeroes
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0) {
                    rows[i] = true;
                    cols[j] = true;
                }
            }
        }


        // Step 2: Set elements to zero based
        // on the marked rows and columns
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (rows[i] || cols[j]) {   //We use OR, not AND, because either the entire row or the entire column must be set to zero.
                    matrix[i][j] = 0;
                }
            }
        }

    }
}
