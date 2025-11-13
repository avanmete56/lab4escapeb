
public class JanitorLeaveToF2State extends State {

    @Override
    public String getDescription(GameModel model) {
        return "You open the door to the hallway, very carefully.\nBoyd's dark as can be.\nThe silence speaks enough to tell you one thing...\nNo one's supposed to be here.";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Continue down the hallway"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.HALL_F2;
    }
}
