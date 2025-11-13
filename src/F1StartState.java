
public class F1StartState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
            You step onto the 1st Floor...
            ...and immediately are put onto the ground again by the wet floor.

            Maybe you should read the signs.
            """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Try the door",
            "Go to the bathroom",
            "Go to Stairs"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.F1_TRY_DOOR;
            case 2:
                return StateID.F1_BATHROOM_LOCKED;
            case 3:
                return StateID.STAIRWELL;
            default:
                return StateID.F1_START;
        }
    }

}
