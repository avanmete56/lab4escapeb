public abstract class State {

    public abstract String getDescription(GameModel model);

    public abstract String[] getOptions(GameModel model);

    public abstract StateID handleInput(int choice, GameModel model);

}
