package com.wise.practice.tictactoe;


public class TicTacToe {

    public enum GameStatus {
        IN_PROGRESS,
        X_WON,
        O_WON,
        DRAW
    }

    private final char[][] board = new char[3][3];

    private char currentPlayer = 'X';

    private GameStatus status = GameStatus.IN_PROGRESS;

    public TicTacToe() {
        // Initialise empty board
        for (int i = 0; i< board.length; i++){
            for (int j = 0; j < board.length; j++){
                board[i][j] = '-';
            }
        }
    }

    public boolean makeMove(int row, int col) {
        boolean move = false;
        // Validate move
        if (row < 0 || row > board.length
                || col < 0 || col > board.length
                || board[row][col] != '-'){
            return move;
        }
        // Place current player's symbol
        char currentPlayer1 = getCurrentPlayer();
        board[row][col] = currentPlayer1;
        this.currentPlayer = (currentPlayer1 == 'X') ? 'O' : 'X';
        move = true;
        // Check for win or draw
        // Switch player if game continues
        return move;
    }

    public boolean checkWinner(char player) {
        // Check rows, columns and diagonals
        return false;
    }

    public GameStatus getStatus() {
        return status;
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }
}
