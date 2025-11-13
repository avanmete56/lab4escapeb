
public class StairwellGoToF3State extends State {

    @Override
    public String getDescription(GameModel model) {
        return "You go to the 3rd floor\nThe construction is ongoing. Tools and equipment are scattered everywhere.\nWatch your step... This seems unsafe.";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Step into Floor 3"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.F3_MAIN;
    }
}
