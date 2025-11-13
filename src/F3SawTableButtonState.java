
public class F3SawTableButtonState extends State {

    @Override
    public String getDescription(GameModel model) {
        return """
                    You press the button.

                    The saw SCREAMS at you.
                    The blade spins, missing you by inches.
                    You gasp, flinch, and get the heck out of the way.

                    You click the button for it to stop...
                    Thankfully it does.

                    Let's just act like this didn't happen.
                    """;
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Keep crawling (very, very slow)"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.F3_RAT_EVENT;
    }

}
