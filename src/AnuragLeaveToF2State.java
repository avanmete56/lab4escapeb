
public class AnuragLeaveToF2State extends State {

    @Override
    public String getDescription(GameModel model) {
        return "You leave Anurags office and step into the hall.\nThe silence of Boyd Science Center at 3am is eerie.";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Continue"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        return StateID.HALL_F2;
    }
}
