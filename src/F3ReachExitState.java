
public class F3ReachExitState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                You finally reached the exit door.
                THe night air hits you, just have to get to the car.

                You step out onto the quad...
                And theres campus police...
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Approach them slowly"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.POLICE_INTERACTION;
    }

}
