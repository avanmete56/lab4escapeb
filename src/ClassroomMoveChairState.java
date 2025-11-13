
public class ClassroomMoveChairState extends State {

    @Override
    public String getDescription(GameModel model) {
        return "You drag a chair underneath one of the ceiling tiles. It wobbly, but it will do, it's your only choice. The ceiling tile looks moveable...";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Push the ceiling tile and climb up",
            "Go back down"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.CEILING_MAIN;
            case 2:
                return StateID.CLASSROOM_START_2;
            default:
                return StateID.CLASSROOM_MOVE_CHAIR;

        }

    }

}
