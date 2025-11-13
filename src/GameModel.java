
public class GameModel {

    public StateID currentState;

    public boolean hasDeskKey = false;
    public boolean hasJanitorKey = false;
    public boolean hasCrowbar = false;
    public boolean isWet = false;
    public boolean footInjury = false;
    public boolean gradeIsA = false;
    public boolean anuragUnlocked = false;
    public boolean janitorUnlocked = false;
    public int loginAttempts = 0;
    public boolean end = false;

    public GameModel() {
        currentState = StateID.CLASSROOM_START;
    }

}
