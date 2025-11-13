
public class F3OverTrashNailState extends State {

    @Override
    public String getDescription(GameModel model) {
        model.footInjury = true;
        return """
                You stepped on a rusty nail.
                Your foot is on fire.
                Your shoe fills instantly.
                """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Rip your shirt and tie it around your foot",
            "Ignore it and run for the exit anyway"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                return StateID.F3_RIP_SHIRT_TIE_FOOT;
            case 2:
                return StateID.F3_RUN_WITH_INJURY;
            default:
                return StateID.F3_OVER_TRASH_NAIL;
        }
    }

}
