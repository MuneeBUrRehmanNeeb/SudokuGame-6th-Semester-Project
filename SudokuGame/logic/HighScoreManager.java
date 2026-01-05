package logic;

import java.io.*;
import java.util.HashMap;
import java.util.Map;


public class HighScoreManager {



    // File jisme scores save honge
    private static final String FILE_NAME = "highscores.dat";

    
    private Map<String, Integer> bestTimes;



    
    public HighScoreManager() {
        loadScores();
    }



    
    private void loadScores() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            // File se HashMap read karo
            bestTimes = (Map<String, Integer>) in.readObject();

        } catch (Exception e) {
            
            bestTimes = new HashMap<>();
        }
    }

    // New score check aur update karne ke liye
    public void checkAndUpdate(String difficulty, int timeInSeconds) {

        
        if (!bestTimes.containsKey(difficulty)
                || timeInSeconds < bestTimes.get(difficulty)) {

            // New best time save karo
            bestTimes.put(difficulty, timeInSeconds);
            saveScores();

            
            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "🏆 New High Score!\nDifficulty: "
                            + difficulty +
                            "\nTime: " + timeInSeconds + " seconds"
            );
        }
    }

    
    private void saveScores() {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            out.writeObject(bestTimes);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
