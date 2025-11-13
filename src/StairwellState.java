
public class StairwellState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
            You're in the stairwell.
            All you see is two old McDonald's cups and some flyers for Title IX.
            Choose your floor.
            """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Floor 1",
            "Floor 2",
            "Floor 3"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.STAIRWELL_GO_TO_F1;
            case 2:
                return StateID.HALL_F2;
            case 3:
                return StateID.STAIRWELL_GO_TO_F3;
            default:
                return StateID.STAIRWELL;
        }
    }

}
