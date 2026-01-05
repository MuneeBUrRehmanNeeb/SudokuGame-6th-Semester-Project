package model;

import java.io.Serializable;


public class SudokuBoard implements Serializable {

    
    private Cell[][] grid = new Cell[9][9];

    
    public SudokuBoard() {
        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++)
                grid[r][c] = new Cell(0, false);
    }

    // Kisi cell ki value lene ke liye
    public int getValue(int row, int col) {
        return grid[row][col].getValue();
    }

    // Kisi cell ki value set karne ke liye
    public void setValue(int row, int col, int value) {
        grid[row][col].setValue(value);
    }

    
    public Cell getCell(int row, int col) {
        return grid[row][col];
    }
}
