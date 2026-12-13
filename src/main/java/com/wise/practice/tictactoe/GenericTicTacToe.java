package com.wise.practice.tictactoe;

import java.util.UUID;

public class GenericTicTacToe {
    public enum Status {
        SUCCESS,
        ERROR,
        WIN
    }

    private final UUID[][] board;
    private final int boardSize;
    private final int winnerCount;

    private boolean gameFinished;

    public GenericTicTacToe(int boardSize, int winnerCount) {
        if (boardSize <= 0 ||
                winnerCount <= 0 ||
                winnerCount > boardSize) {
            throw new IllegalArgumentException("Invalid configuration");
        }
        this.boardSize = boardSize;
        this.board = new UUID[boardSize][boardSize];
        this.winnerCount = winnerCount;
        this.gameFinished =false;
    }

    public Status move(UUID player, int x, int y) {
        Status result = Status.ERROR;
        if (player == null ||
                x < 0 || x >= boardSize ||
                y < 0 || y >= boardSize ||
                gameFinished) {
            return result;
        }
        if (board[x][y] != null){
            return result;
        }else {
            board[x][y] = player;
            result = Status.SUCCESS;
        }

        ////For horizontal winner detection
        int count = 1; //consider current move
        //check right
        int col1 = y +1;
        int row1 = x;
        while (col1 < boardSize && player.equals(board[row1][col1])){
            count++;
            col1++;
        }
        //check left
        col1 = y -1;
        while (col1 >= 0 && player.equals(board[row1][col1])){
            count++;
            col1--;
        }
        if (count >= this.winnerCount ){
            this.gameFinished = true;
            return Status.WIN;
        }

        //For vertical winner detection
        count = 1;
        col1 = y;
        //check down
        row1 = x+1;
        while (row1 < boardSize
                && player.equals(board[row1][col1])){
            row1++;
            count++;
        }
        //chek up
        row1 = x - 1;
        while (row1 >= 0
                && player.equals(board[row1][col1])){
            row1--;
            count++;
        }
        if (count >= this.winnerCount ){
            this.gameFinished = true;
            return Status.WIN;
        }

        //For diagonal winner detection
        // Diagonal ↘ and ↖ winner detection
        int cnt = 1; // Include the latest move (x, y)
        // Check down-right ↘
        int row = x + 1;
        int col = y + 1;
        while (row < boardSize && col < boardSize
                && player.equals(board[row][col])) {
            cnt++;
            row++;
            col++;
        }
        // Check up-left ↘
        row = x - 1;
        col = y - 1;
        while (row >= 0 && col >= 0
                && player.equals(board[row][col])) {
            cnt++;
            row--;
            col--;
        }
        // Check whether player has won
        if (cnt >= winnerCount) {
            gameFinished = true;
            return Status.WIN;
        }

        //Diagonal detection from other direction
        cnt = 1; // Include the latest move (x, y)
        //check down-left
        row = x + 1;
        col = y-1;
        while (row < boardSize && col >=0
                && player.equals(board[row][col])){
            cnt++;
            row++;
            col--;
        }
        //check up-right
        row = x - 1;
        col = y + 1;
        while (row >=0 && col < boardSize
                && player.equals(board[row][col])){
            cnt++;
            row--;
            col++;
        }
        // Check whether player has won
        if (cnt >= winnerCount) {
            gameFinished = true;
            return Status.WIN;
        }

        return result;
    }

    private boolean checkWinner(UUID player, int x, int y) {
        // TODO
        return false;
    }
}
