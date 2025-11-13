
public class ClassroomStartState extends State {

    @Override
    public String getDescription(GameModel model) {
        return "You wake up slumped over a desk in Boyd Science Center. It's 3 AM. The light are humming, the room is empty, and your GPA is in danger. The door is your only hope... probably.";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Try the door"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.CLASSROOM_CHECK_DOOR;
            default:
                return StateID.CLASSROOM_START;
        }
    }

}
