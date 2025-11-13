
public class CeilingAnuragState extends State {

    @Override
    public String getDescription(GameModel model) {
        model.anuragUnlocked = true;
        return "After crawling through the ceiling you end up in Anurag's office.\nIt's a neatly organized office, spotless as can be.\nYou know you are in your professor's office.";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Look around the office."
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.ANURAG_START;
    }
}
