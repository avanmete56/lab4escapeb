
public class ClassroomCheckDoorState extends State {

    @Override
    public String getDescription(GameModel model) {
        return "You try the door. Well, of course, its locked. Almost as if a C student should be paying attention and leaving class on time, not at 3am.";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Go back to looking around the classroom"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.CLASSROOM_START_2;
    }
}
