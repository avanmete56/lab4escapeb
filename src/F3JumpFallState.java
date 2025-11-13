
public class F3JumpFallState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                You attempt to make an impressive hurdle over the concrete barrier.
                You made it! Kind-of...
                You landed dricetly on your face. 
                You have lost the battle, but your are about to win the war.
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Keep going towards the exit"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.F3_REACH_EXIT;
    }

}
