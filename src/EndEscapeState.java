
public class EndEscapeState extends State {

    @Override
    public String getDescription(GameModel model) {
        model.end = true;
        return """
                The officer pauses.
                Checks your grades.
                Sees your A.

                "Welp, you obviously take school seriously."

                They let you go.
                You limp to your car.
                You drive home.

                You escaped Boyd Science Center.
                At 3am.
                With some dignity. And maybe a crowbar.
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "THE END"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.END_ESCAPE;
    }

}
