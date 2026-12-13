package com.ARQ.practice;

import java.util.ArrayDeque;
import java.util.Deque;

/*
Given a grid containing '1' for land and '0' for water, count the islands.
Land belongs to the same island when connected horizontally or vertically—not diagonally.

The DFS solution. Each time the scan finds '1', it counts a new island, then explore() marks all connected land visited.
Complexity: O(rows × columns) time, because each cell is processed a bounded number of times. Worst-case auxiliary space is O(rows × columns) for recursive calls.

explanation -
    I scan every cell.
    When I find unvisited land, I increment the island count and use DFS to mark all connected land visited.
    This prevents counting the same island again.
    The time complexity is O(rows × columns), and the recursion stack can use O(rows × columns) space in the worst case.

    I mark each cell visited before exploring its neighbours to prevent revisiting it during traversal and counting it again during the outer scan.

    BFS complexity: O(rows × columns) time and O(rows × columns) worst-case auxiliary space for the queue.
    Each land cell is marked when enqueued, so it enters the queue at most once.
 */
public class NumberOfIslands {



    public int numIslands(char[][] grid){
        int islands = 0;

        for  (int i= 0 ; i < grid.length; i++){
            for  (int j = 0; j < grid[i].length; j++){

                if (grid[i][j] == '1'){
                    islands++;
                    //explore(grid, i, j);    //For DFS
                    exploreBfs(grid, i, j); //For BFS
                }
            }
        }
        return islands;
    }

    /*
    It marks the current land cell visited, then explores all connected land in four directions. This is depth-first search (DFS).
     */
    private void explore(char[][] grid, int row, int column){
        if ( row < 0
                || row >= grid.length
                || column < 0
                || column >= grid[row].length
                || grid[row][column] == '0' ) {
            return;
        }

        grid[row][column] = '0';
        explore(grid, row-1, column);        // up
        explore(grid, row+1, column);        // down
        explore(grid, row, column-1);        // left
        explore(grid, row, column+1);        // right
    }

    private void exploreBfs(char[][] grid, int row, int column) {

        int[][] directions = {
                {-1, 0}, // Up
                {1, 0},  // Down
                {0, -1}, // Left
                {0, 1}   // Right
        };

        Deque<int[]> queue = new ArrayDeque<>();
        // Mark the starting cell visited.
        grid[row][column] = '0';
        // Add its coordinates to a queue.
        queue.addLast(new int[]{row, column});

        while (!queue.isEmpty()) {
            int[] cell = queue.removeFirst();
            int currentRow = cell[0];
            int currentColumn = cell[1];

            // Check this cell's four neighbours.
            for (int[] direction : directions) {
                int nextRow = currentRow + direction[0];
                int nextColumn = currentColumn + direction[1];

                // Your existing boundary check, land check,
                // marking visited and enqueueing go here.
                if (nextRow>=0
                        && nextRow < grid.length
                        && nextColumn >= 0
                        && nextColumn < grid[nextRow].length
                        && grid[nextRow][nextColumn] == '1' ){

                    grid[nextRow][nextColumn] = '0';
                    queue.addLast(new int[]{nextRow, nextColumn});
                }
            }

            /*//upward
            int nextRow = currentRow - 1;
            int nextColumn = currentColumn;

            if (nextRow>=0
                && nextRow < grid.length
                && nextColumn >= 0
                && nextColumn < grid[nextRow].length
                && grid[nextRow][nextColumn] == '1' ){

                grid[nextRow][nextColumn] = '0';
                queue.addLast(new int[]{nextRow, nextColumn});
            }

            //Down
            nextRow = currentRow + 1;
            nextColumn = currentColumn;

            if (nextRow>=0
                    && nextRow < grid.length
                    && nextColumn >= 0
                    && nextColumn < grid[nextRow].length
                    && grid[nextRow][nextColumn] == '1' ){

                grid[nextRow][nextColumn] = '0';
                queue.addLast(new int[]{nextRow, nextColumn});
            }

            //Left
            nextRow = currentRow ;
            nextColumn = currentColumn - 1;

            if (nextRow>=0
                    && nextRow < grid.length
                    && nextColumn >= 0
                    && nextColumn < grid[nextRow].length
                    && grid[nextRow][nextColumn] == '1' ){

                grid[nextRow][nextColumn] = '0';
                queue.addLast(new int[]{nextRow, nextColumn});
            }

            //Right
            nextRow = currentRow ;
            nextColumn = currentColumn + 1;

            if (nextRow>=0
                    && nextRow < grid.length
                    && nextColumn >= 0
                    && nextColumn < grid[nextRow].length
                    && grid[nextRow][nextColumn] == '1' ){

                grid[nextRow][nextColumn] = '0';
                queue.addLast(new int[]{nextRow, nextColumn});
            }*/
        }
    }
}
