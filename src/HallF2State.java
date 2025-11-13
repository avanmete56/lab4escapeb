
public class HallF2State extends State {

    @Override
    public String getDescription(GameModel model) {
        return "Welcome to the second floor hallway of Boyd Science Center.\nYou've been here many times, but this time is different.\nTheres no one else here.\nAnd it's 3am...";
    }

    @Override
    public String[] getOptions(GameModel model) {
        boolean canEnterAnurag = model.anuragUnlocked || model.hasJanitorKey;
        boolean canEnterJanitor = model.janitorUnlocked || model.hasJanitorKey;

        return new String[]{
            "Go to the stairwell",
            canEnterAnurag ? "Enter Anurag's office" : "Try Anurag's office door (locked)",
            canEnterJanitor ? "Enter the Janitor's closet" : "Try the Janitor's closet door (locked)"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        boolean canEnterAnurag = model.anuragUnlocked || model.hasJanitorKey;
        boolean canEnterJanitor = model.janitorUnlocked || model.hasJanitorKey;

        switch (choice) {
            case 1:
                return StateID.STAIRWELL;
            case 2:
                return canEnterAnurag ? StateID.ANURAG_START : StateID.HALL_F2;
            case 3:
                return canEnterJanitor ? StateID.JANITOR_START : StateID.HALL_F2;
            default:
                return StateID.HALL_F2;
        }
    }

}
