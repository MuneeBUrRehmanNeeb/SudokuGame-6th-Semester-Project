package logic;

import model.SudokuBoard;


public class Validator {

    // Check karta hai move valid hai ya nahi
    public static boolean isValidMove(SudokuBoard board, int row, int col, int num) {


        
        // Row aur column check
        for (int i = 0; i < 9; i++) {
            if (board.getValue(row, i) == num && i != col)
                return false;

            if (board.getValue(i, col) == num && i != row)
                return false;
        }

        // 3x3 box ka start point
        int boxRow = (row / 3) * 3;
        int boxCol = (col / 3) * 3;

        
        for (int r = boxRow; r < boxRow + 3; r++)
            for (int c = boxCol; c < boxCol + 3; c++)
                if (board.getValue(r, c) == num && (r != row || c != col))
                    return false;

        return true;
    }
}
