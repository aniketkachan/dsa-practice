package com.capitalone;
/*
Given a two-dimensional integer matrix and an array of commands, execute each command sequentially and return the resulting matrix.
The following five commands are supported:
Command	            Operation
swapRows r1 r2	    Swap two rows
swapColumns c1 c2	Swap two columns
reverseRow r	    Reverse elements in a row
reverseColumn c	    Reverse elements in a column
rotate90Clockwise	Rotate the entire matrix 90° clockwise

e.g. int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};

String[] commands = {
    "swapRows 0 2",
    "swapColumns 0 1",
    "reverseRow 1",
    "rotate90Clockwise"
};

Output -
{
    {2, 6, 8},
    {1, 4, 7},
    {3, 5, 9}
}
e.g.2 - int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6}
};

String[] commands = {
    "rotate90Clockwise"
};
Output - {
    {4, 1},
    {5, 2},
    {6, 3}
}

Constraints
- Matrix can be square or rectangular.
- All commands and indices are valid.
- 1 ≤ rows, columns ≤ 100
- 1 ≤ commands.length ≤ 100
- Commands must be executed in the given order.
- You may create a new matrix when required.

Memory trick: Swap rows → swap references. Swap columns → iterate through rows and swap values.

Remember the difference
Operation	    Row index	    Column index
Swap rows	    Swap references	Not required
Swap columns	Iterate 	    Fixed
Reverse row	    Fixed	        Two pointers
Reverse column	Two pointers	Fixed

 */
public class MatrixCommandSimulation {

    public int[][] solution(int[][] matrix, String[] commands) {

        for (String command : commands) {

            String[] parts = command.split(" ");

            switch (parts[0]) {

                case "swapRows":
                    swapRows(matrix,
                            Integer.parseInt(parts[1]),
                            Integer.parseInt(parts[2]));
                    break;

                case "swapColumns":
                    swapColumns(matrix,
                            Integer.parseInt(parts[1]),
                            Integer.parseInt(parts[2]));
                    break;

                case "reverseRow":
                    reverseRow(matrix,
                            Integer.parseInt(parts[1]));
                    break;

                case "reverseColumn":
                    reverseColumn(matrix,
                            Integer.parseInt(parts[1]));
                    break;

                case "rotate90Clockwise":
                    matrix = rotate90Clockwise(matrix);
                    break;
            }
        }

        return matrix;
    }

    /*
    Complexity:
- Time: O(1)
- Auxiliary space: O(1)
     */
    private void swapRows(int[][] matrix, int r1, int r2) {

        int[] temp = matrix[r1];
        matrix[r1] = matrix[r2];
        matrix[r2] = temp;
    }

    //Complexity: Time O(m), auxiliary space O(1), where m is the number of rows.
    private void swapColumns(int[][] matrix, int c1, int c2) {

        for (int i = 0; i < matrix.length; i++) {
            int temp = matrix[i][c1];
            matrix[i][c1] = matrix[i][c2];
            matrix[i][c2] = temp;
        }
    }

    //Complexity: Time O(n), auxiliary space O(1), where n is the number of columns.
    private void reverseRow(int[][] matrix, int row) {

        int left = 0;
        int right = matrix[row].length - 1;

        while (left < right) {

            int temp = matrix[row][left];
            matrix[row][left] = matrix[row][right];
            matrix[row][right] = temp;

            left++;
            right--;
        }
    }

    //Time O(m), auxiliary space O(1).
    private void reverseColumn(int[][] matrix, int col) {

        int top = 0;
        int bottom = matrix.length - 1;

        while (top < bottom) {

            int temp = matrix[top][col];
            matrix[top][col] = matrix[bottom][col];
            matrix[bottom][col] = temp;

            top++;
            bottom--;
        }
    }

    private int[][] rotate90Clockwise(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int[][] result = new int[n][m];

        // Step 1: Transpose
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                result[j][i] = matrix[i][j];    //Exchange row and column indices
            }
        }

        // Step 2: Reverse each row
        for (int i = 0; i < result.length; i++) {
            reverseRow(result, i);
        }

        return result;
    }



}
