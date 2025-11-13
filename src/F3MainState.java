
public class F3MainState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                You step out onto the 3rd floor.
                The entire hall is a construction zone.

                A mountain of trash bags, plywood, tools, and caution tape...
                It's like they constantly think about working, but get nothing done.

                The exit door on the other side has been left open...
                You just have to get past.
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Climb over the pile of trash",
            "Crawl under the saw table around it",
            "Try to jump over the concrete barriers",
            "Go back to the stairs"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.F3_OVER_TRASH;
            case 2:
                return StateID.F3_AROUND_TRASH;
            case 3:
                return StateID.F3_JUMP_FALL;
            case 4:
                return StateID.STAIRWELL;
            default:
                return StateID.F3_MAIN;
        }
    }
}
