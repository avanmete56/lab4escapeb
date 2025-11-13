
public class F3RipShirtTieFootState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                You rip a strip from your shirt and tie it tightly around your foot.
                It's not great, but it sure gets the job done.

                You're crying, and limping, but moving.
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Keep moving toward the exit"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.F3_REACH_EXIT;
    }
}
