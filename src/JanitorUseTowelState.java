
public class JanitorUseTowelState extends State {

    @Override
    public String getDescription(GameModel model) {
        model.isWet = false;
        return "You grab the stained janitor towel and dry off.\nYou may be covered in grease but at least you won't squeak around everywhere now.";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Go Back"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.JANITOR_START;
    }

}
