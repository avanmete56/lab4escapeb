
public class F3OverTrashState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                You start climbing up over the mountain of trash bags.
                They move and crinkle loudly under your feet.

                You get close to the end when...
                *SHING*

                Something sharp goes straight through your foot...
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Look at what happened"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.F3_OVER_TRASH_NAIL;
    }
}
