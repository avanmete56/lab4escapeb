
public class ClassroomSearchDeskState extends State {

    @Override
    public String getDescription(GameModel model) {
        if (!model.hasDeskKey) {
            return "You search through the desk used by multiple professors. Between the nursing notes, calculators, and numerous random items, finally you find a small key. \n\n You take the key. Hopefully it does something. \n (It does not).";
        } else {
            return "You've been here, nothings here anymore. You have the (useless) key of destiny.";
        }
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Go back to looking around the room."
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        model.hasDeskKey = true;
        return StateID.CLASSROOM_START_2;
    }

}
