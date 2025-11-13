
public class F1TryDoorState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                You try to open the back doors on floor 1.
                Welp, they are locked.
                This is a very secure building.
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        if (model.hasCrowbar) {
            return new String[]{
                "Use the Crowbar to pry the door open",
                "Go back to stairs"
            };
        } else {
            return new String[]{
                "You need something to pry it open...",
                "Go back to stairs"
            };
        }
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        if (model.hasCrowbar) {
            switch (choice) {
                case 1:
                    return StateID.F1_USE_CROWBAR;
                case 2:
                    return StateID.STAIRWELL;
                default:
                    return StateID.F1_TRY_DOOR;
            }
        } else {
            switch (choice) {
                case 1:
                    return StateID.F1_NEED_CROWBAR;
                case 2:
                    return StateID.STAIRWELL;
                default:
                    return StateID.F1_TRY_DOOR;
            }
        }
    }

}
