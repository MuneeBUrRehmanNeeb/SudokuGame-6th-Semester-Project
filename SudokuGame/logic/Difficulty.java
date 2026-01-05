package logic;

// Difficulty levels define karti hai
public enum Difficulty {

    
    EASY(35),

    
    MEDIUM(45),


    HARD(55);



    
    public final int removeCount;

    Difficulty(int removeCount) {
        this.removeCount = removeCount;
    }
}
