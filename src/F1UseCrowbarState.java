
public class F1UseCrowbarState extends State {

    @Override
    public String getDescription(GameModel model) {

        return """
                You wedge the crowbar between the door frame and pull as hard as you can.
                The lock snaps in half very loud.
                You step outside, hoping no one heard...

                and there's campus police, waiting for you.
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
        return StateID.END_ARREST_CROWBAR;
    }
}
