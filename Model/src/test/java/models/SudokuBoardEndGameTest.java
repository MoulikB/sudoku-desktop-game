package models;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import sudoku.model.exceptions.FillingBoardSudokuException;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

/**
 * Tests for SudokuBoard.checkEndGame(), which the GUI (GameController)
 * calls to decide whether the player has won.
 */
public class SudokuBoardEndGameTest {

    @Test
    void solvedBoardIsEndGame() throws FillingBoardSudokuException {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();

        assertTrue(board.checkEndGame());
    }

    @Test
    void emptyBoardIsNotEndGame() {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());

        assertFalse(board.checkEndGame());
    }

    @Test
    void boardWithOneEmptyCellIsNotEndGame() throws FillingBoardSudokuException {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();

        // clear one cell, so the board is valid but not finished
        board.setField(0, 0, 0);

        assertFalse(board.checkEndGame());
    }

    @Test
    void fullButInvalidBoardIsNotEndGame() throws FillingBoardSudokuException {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();

        // copy the value from (1, 0) into (0, 0): every cell is still filled,
        // but row 0 now has the same number twice
        int duplicate = board.getField(1, 0).getValue();
        board.setField(0, 0, duplicate);

        assertFalse(board.checkEndGame());
    }
}