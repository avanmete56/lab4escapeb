
public class AnuragStartState extends State {

    @Override
    public String getDescription(GameModel model) {
        return "You know where you are.\nAnurag left his computer on...";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Check the computer",
            "Search the desk",
            "Leave to the hallway"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.ANURAG_COMPUTER_LOGIN;
            case 2:
                return StateID.ANURAG_DESK_SEARCH;
            case 3:
                return StateID.ANURAG_LEAVE_TO_F2;
            default:
                return StateID.ANURAG_START;
        }
    }
}
