
public class AnuragDeskSearchState extends State {

    @Override
    public String getDescription(GameModel model) {
        return "You open the desk drawer.\nInside it is\n - Anurag's next research paper\n - a granola bar\n - A sticky note reading \"Canvas Password: CPSC211\"\n";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Go Back"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.ANURAG_START;
    }
}
