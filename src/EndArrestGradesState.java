
public class EndArrestGradesState extends State {

    @Override
    public String getDescription(GameModel model) {
        model.end = true;
        return """
                The officer pauses.
                He saw your grades.
                He saw your C.

                He loooks at you.
                He looks at Boyd Science Center.
                He looks back at you.

                "Yeah... Good story pal. You're coming with us."

                You get arrested for:
                 - Breaking out of Boyd Science Center
                 - Property damage
                 
                And you are judged for your bad grades.

                Better luck next time.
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
        return StateID.END_ARREST_GRADES;
    }

}
