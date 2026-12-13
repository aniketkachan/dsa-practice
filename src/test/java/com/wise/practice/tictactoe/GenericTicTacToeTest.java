package com.wise.practice.tictactoe;

import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class GenericTicTacToeTest {

    @Test
    void shouldReturnSuccessForValidMove() {
        GenericTicTacToe game =
                new GenericTicTacToe(5, 3);

        UUID player = UUID.randomUUID();

        assertEquals(
                GenericTicTacToe.Status.SUCCESS,
                game.move(player, 0, 0)
        );
    }

    @Test
    void shouldReturnErrorForDuplicateMove() {
        GenericTicTacToe game =
                new GenericTicTacToe(5, 3);

        UUID player1 = UUID.randomUUID();
        UUID player2 = UUID.randomUUID();

        assertEquals(
                GenericTicTacToe.Status.SUCCESS,
                game.move(player1, 0, 0)
        );

        assertEquals(
                GenericTicTacToe.Status.ERROR,
                game.move(player2, 0, 0)
        );
    }

    @Test
    void shouldDetectHorizontalWin() {
        GenericTicTacToe game =
                new GenericTicTacToe(5, 3);

        UUID player = UUID.randomUUID();

        assertEquals(
                GenericTicTacToe.Status.SUCCESS,
                game.move(player, 1, 1)
        );

        assertEquals(
                GenericTicTacToe.Status.SUCCESS,
                game.move(player, 1, 2)
        );

        assertEquals(
                GenericTicTacToe.Status.WIN,
                game.move(player, 1, 3)
        );
    }
}
