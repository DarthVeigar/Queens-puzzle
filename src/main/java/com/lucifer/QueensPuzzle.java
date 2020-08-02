package com.lucifer;

public class QueensPuzzle {

    private boolean[][] board = null;
    private long numberOfSolutions = 0;

    public void getQueensPuzzleSolution(int size) {
        board = new boolean[size][size];
        placeQueen(0);
    }

    private void placeQueen(int row) {
        // Found a solution
        if (row == board.length) {
            numberOfSolutions++;
            System.out.println(numberOfSolutions + ":");
            System.out.println(getSolutionString());
        } else {
            for (int col = 0; col < board.length; col++) {
                if (!hasConflict(row, col)) {
                    // Place queen
                    board[row][col] = true;
                    placeQueen(row + 1);
                    board[row][col] = false;
                }
            }
        }
    }

    private boolean hasConflict(int row, int col) {
        // Vertical
        for (int i = row; i >= 0; i--) {
            if (board[i][col])
                return true;
        }
        // Left diagonal
        for (int i = 1; (row - i >= 0) && (col - i >= 0); i++) {
            if (board[row - i][col - i])
                return true;
        }
        // Right diagonal
        for (int i = 1; (row - i >= 0) && (col + i < board.length); i++) {
            if (board[row - i][col + i])
                return true;
        }
        return false;
    }

    public long getNumberOfSolutions() {
        return numberOfSolutions;
    }

    private String getSolutionString() {
        StringBuilder res = new StringBuilder();
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board.length; col++) {
                if (board[row][col])
                    res.append("x ");
                else
                    res.append("o ");
            }
            res.append("\n");
        }
        return res.toString();
    }
}