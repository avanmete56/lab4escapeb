
public class AnuragGradeMenuState extends State {

    @Override
    public String getDescription(GameModel model) {
        return "CPSC 211 Gradebook:\n\n"
                + "Your current grade: C\n\n"
                + "You hover over the edit field.\n"
                + "A voice deep inside says... \"Is this ethical?\"\n"
                + "Another voice says... \"You're a CS major, ethics was never part of the curriculum.\"\n";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Change grade to A",
            "Leave it alone"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.ANURAG_CHANGE_GRADE_SUCCESS;
            case 2:
                return StateID.ANURAG_START;
            default:
                return StateID.ANURAG_GRADE_MENU;
        }
    }
}
