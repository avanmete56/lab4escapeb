
public class StairwellGoToF1State extends State {

    @Override
    public String getDescription(GameModel model) {
        return "You walk down the stairwell to floor 1\nMaybe there's something down here...";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Continue"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.F1_START;
    }
}
