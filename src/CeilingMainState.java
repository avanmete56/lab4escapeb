
public class CeilingMainState extends State {

    @Override
    public String getDescription(GameModel model) {
        return "You pull yourself up into the ceiling. It's dark, dusty, and compact. There's two openings, one left, one right. You can see into both. \n Left: Your Professor Anurag's Office. \n Right: The Janitor's Closet.\n Which way will you go...";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Go Left (To Anurag's Office)",
            "Go Right (To Janitor's Closet)",
            "Go Back to Classroom"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.CEILING_ANURAG;
            case 2:
                return StateID.CEILING_JANITOR;
            case 3:
                return StateID.CLASSROOM_START;
            default:
                return StateID.CEILING_MAIN;
        }
    }
}
