
public class AnuragComputerCanvasState extends State {

    @Override
    public String getDescription(GameModel model) {
        return "You successfully log into Canvas.\n"
                + "Courses listed:\n"
                + " - CPSC 211: Computer Science 2\n"
                + " - CPSC 495: Computer Science Seminar\n";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Open CPSC 211",
            "Log out"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.ANURAG_GRADE_MENU;
            case 2:
                return StateID.ANURAG_START;
            default:
                return StateID.ANURAG_COMPUTER_CANVAS;
        }
    }
}
