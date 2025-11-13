
public class EndArrestCrowbarState extends State {

    @Override
    public String getDescription(GameModel model) {
        String areYouWetComment = model.isWet ? "\nYou are also still soaking wet. Good look for the mugshot." : "";
        model.end = true;
        return """
                The officer's see the broken door.
                They see you.
                They see a crowbar.


                And you are arrested for breaking and entering.
                """ + areYouWetComment;

    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{"THE END"};
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.END_ARREST_CROWBAR;
    }

}
