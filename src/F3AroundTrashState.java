
public class F3AroundTrashState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
               You decide that stepping on trash (or nails) is not ideal.
               You go around the trash pile.

               There's a low saw table in the way.
               If you want through you'll have to crawl under it.
               """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Crawl under the saw table",
            "Go back"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.F3_SAW_TABLE_CRAWL;
            case 2:
                return StateID.F3_MAIN;
            default:
                return StateID.F3_AROUND_TRASH;
        }
    }
}
