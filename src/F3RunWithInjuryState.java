
public class F3RunWithInjuryState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                You decide that tending to the wound is for the weak.
                You limp-run to the exit anyways, leaving your bloody DNA all over the place.

                This is not the ideal scenario, but you are close.
                Just Keeep Going.
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Continue"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.F3_REACH_EXIT;
    }
}
