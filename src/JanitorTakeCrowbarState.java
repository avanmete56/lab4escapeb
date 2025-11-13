
public class JanitorTakeCrowbarState extends State {

    @Override
    public String getDescription(GameModel model) {
        model.hasCrowbar = true;
        return "You take the crowbar from the corner.\nYou think it may become useful later on.\nJust... Be Careful.";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Go Back"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.JANITOR_START;
    }

}
