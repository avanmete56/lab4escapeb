
public class F1NeedCrowbarState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                You are NOT opening that door with your bare hands pal.
                You need to go find something to pry that door open.
                Somthing metal.
                Maybe something... Crowbar-Shaped.
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Go back to the stairs"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.STAIRWELL;
    }

}
