
public class F3RatEventState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                You keep crawling...
                The floor smells. Well, like an unfinished floor.

                zoom-
                Something flashes past you.

                You freeze.
                You stare.
                It stares.

                A little rat.
                It turns and runs.
                What even just happened.
                Who knows at this point.
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Continue crawling... Because what even..."
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.F3_REACH_EXIT;
    }
}
