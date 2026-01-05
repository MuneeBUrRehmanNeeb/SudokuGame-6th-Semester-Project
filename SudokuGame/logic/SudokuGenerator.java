package logic;

import model.SudokuBoard;
import java.util.Random;

// Ye class naya Sudoku generate karti hai
public class SudokuGenerator {

    public static SudokuBoard generate(Difficulty difficulty) {

        SudokuBoard board = new SudokuBoard();

        
        SudokuSolver.solve(board);

        Random rand = new Random();
        int removed = difficulty.removeCount;

        
        while (removed > 0) {
            int r = rand.nextInt(9);
            int c = rand.nextInt(9);

            if (board.getValue(r, c) != 0) {
                board.setValue(r, c, 0);
                removed--;
            }
        }
        return board;
    }
}
