
public class ClassroomStart2State extends State {

    @Override
    public String getDescription(GameModel model) {
        return "The room is empty, you have a couple options.";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Search the desk",
            "Move a chair to access ceiling..."
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.CLASSROOM_SEARCH_DESK;
            case 2:
                return StateID.CLASSROOM_MOVE_CHAIR;
            default:
                return StateID.CLASSROOM_START_2;
        }
    }
}
