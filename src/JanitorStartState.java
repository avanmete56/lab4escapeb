
public class JanitorStartState extends State {

    @Override
    public String getDescription(GameModel model) {
        model.isWet = true;
        model.janitorUnlocked = true;
        return "You crawl over the janitor's office and fall directly into a mop bucket.\nWater goes everywhere, you are now absolutely soaked.\nEvery step you take makes a loud squeeking noise.\nYou might want to do something about this, it could cause problems later...";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Use the towel to dry off",
            "Take the crowbar leaning in the corner",
            "Take the janitor's key ring",
            "Leave to the hallway"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.JANITOR_USE_TOWEL;
            case 2:
                return StateID.JANITOR_TAKE_CROWBAR;
            case 3:
                return StateID.JANITOR_TAKE_KEYS;
            case 4:
                return StateID.JANITOR_LEAVE_TO_F2;
            default:
                return StateID.JANITOR_START;
        }
    }
}
