
public class PoliceInteractionState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                The campus police stop you.

                "Uhh what are you doing on the quad at 3am..."

                You tell them.

                They look you up.
                They see it all.
                Your record.
                Your Grades...
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Wait and see..."
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        if (model.gradeIsA) {
            return StateID.END_ESCAPE;
        } else {
            return StateID.END_ARREST_GRADES;
        }
    }

}
