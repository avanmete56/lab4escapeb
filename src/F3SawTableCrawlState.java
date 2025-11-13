
public class F3SawTableCrawlState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                You go to hands and knees, ready to crawl under the table.
                It's dark, dusty, and you're inches from a huge circular saw blade.

                You notice a big red button on the saw...
                It's a very tempting button...
                Just knowing it's there... I want to press it...
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Press the button (whats the worst that can happen)",
            "Keep crawling carefully"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.F3_SAW_TABLE_BUTTON;
            case 2:
                return StateID.F3_RAT_EVENT;
            default:
                return StateID.F3_SAW_TABLE_CRAWL;
        }
    }
}
