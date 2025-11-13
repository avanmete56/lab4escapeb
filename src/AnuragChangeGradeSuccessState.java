
public class AnuragChangeGradeSuccessState extends State {

    @Override
    public String getDescription(GameModel model) {
        model.gradeIsA = true;
        return """
            You change your grade in CPSC211 to an A.
            
            Are you now an academic fraud?
            Sure...

            But are you an A student?
            Yep.

            Winners never quit.
                """;//This """ thing is something i wish i looked up at the start of the lab...
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Turn off and step away from the computer"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.ANURAG_START;
    }
}
