package ui;

import javax.swing.*;
import java.awt.*;
import model.*;
import logic.*;

public class SudokuGridPanel extends JPanel {

    private JTextField[][] fields = new JTextField[9][9];
    private SudokuBoard board;

    public SudokuGridPanel() {
        setLayout(new GridLayout(9, 9));
        board = new SudokuBoard();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                JTextField tf = new JTextField();
                tf.setHorizontalAlignment(JTextField.CENTER);
                fields[r][c] = tf;
                add(tf);
            }
        }
    }

    public void newGame(Difficulty difficulty) {
        board = SudokuGenerator.generate(difficulty);
        refresh();
    }

    public void solve() {
        SudokuSolver.solve(board);
        refresh();
    }

    private void refresh() {
        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++) {
                int val = board.getValue(r, c);
                fields[r][c].setText(val == 0 ? "" : String.valueOf(val));
            }
    }
}
