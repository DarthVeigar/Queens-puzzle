package com;

import com.lucifer.QueensPuzzle;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class QueensPuzzleTest {

    // All these numbers are according to https://en.wikipedia.org/wiki/Eight_queens_puzzle#Counting_solutions
    @Test
    public void checkBoardSize1() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(1);
        assertEquals(1L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize2() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(2);
        assertEquals(0L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize3() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(3);
        assertEquals(0L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize4() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(4);
        assertEquals(2L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize5() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(5);
        assertEquals(10L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize6() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(6);
        assertEquals(4L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize7() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(7);
        assertEquals(40L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize8() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(8);
        assertEquals(92L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize9() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(9);
        assertEquals(352L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize10() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(10);
        assertEquals(724L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize11() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(11);
        assertEquals(2680L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize12() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(12);
        assertEquals(14200L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize13() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(13);
        assertEquals(73712L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize14() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(14);
        assertEquals(365596L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize15() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(15);
        assertEquals(2279184L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize16() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(16);
        assertEquals(14772512L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize17() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(17);
        assertEquals(95815104L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize18() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(18);
        assertEquals(666090624L, puzzle.getNumberOfSolutions());
    }

    @Test
    public void checkBoardSize19() {
        QueensPuzzle puzzle = new QueensPuzzle();
        puzzle.getQueensPuzzleSolution(19);
        assertEquals(4968057848L, puzzle.getNumberOfSolutions());
    }
}