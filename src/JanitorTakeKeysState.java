
public class JanitorTakeKeysState extends State {

    @Override
    public String getDescription(GameModel model) {
        model.hasJanitorKey = true;
        return "You take the janitors key ring.\nWhile it's loud as can be, maybe you can use it to do some shenanigans...";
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
