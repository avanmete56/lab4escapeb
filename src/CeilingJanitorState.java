
public class CeilingJanitorState extends State {

    @Override
    public String getDescription(GameModel model) {
        model.janitorUnlocked = true;
        return """
                You lower yourself through the ceiling...
                ...Into the janitor's office...
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{"Continue..."};
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.JANITOR_START;
    }

}
