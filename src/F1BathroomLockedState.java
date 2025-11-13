
public class F1BathroomLockedState extends State {

    @Override
    public String getDescription(GameModel model) {
        String hasKey = model.hasJanitorKey ? "For some reason the janitor key doesn't work..." : "";
        return "The bathroom is locked. " + hasKey + "\n\nYour suffering continues...";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Go Back"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.F1_START;
    }
}
