package ui;

import javax.swing.*;
import java.awt.*;
import logic.Difficulty;


public class MainWindow extends JFrame {

    private SudokuGridPanel gridPanel;

    public MainWindow() {

        
        setTitle("Sudoku Game");

        // Window ka size
        setSize(500, 600);

        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Layout set
        setLayout(new BorderLayout());

        
        gridPanel = new SudokuGridPanel();
        add(gridPanel, BorderLayout.CENTER);

        // Control panel
        JPanel controls = new JPanel();



        // Difficulty dropdown
        JComboBox<Difficulty> difficultyBox =
                new JComboBox<>(Difficulty.values());

        JButton newGameBtn = new JButton("New Game");
        JButton solveBtn = new JButton("Solve");




        
        newGameBtn.addActionListener(e ->
                gridPanel.newGame(
                        (Difficulty) difficultyBox.getSelectedItem()
                ));

        
        solveBtn.addActionListener(e -> gridPanel.solve());

        
        controls.add(difficultyBox);
        controls.add(newGameBtn);
        controls.add(solveBtn);

        add(controls, BorderLayout.SOUTH);

        setVisible(true);
    }
}
