package logic;


public enum Difficulty {

    // Easy me kam cells remove
    EASY(35),



    // Medium me zyada
    MEDIUM(45),

    // Hard me bohot zyada
    HARD(55);


    
    // Kitne cells remove honge
    public final int removeCount;

    Difficulty(int removeCount) {
        this.removeCount = removeCount;
    }
}
