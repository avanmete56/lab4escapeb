
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;

public class SaveLoadTest {

    @Test
    public void testSaveAndLoad() {
        GameModel model = new GameModel();
        model.currentState = StateID.ANURAG_CHANGE_GRADE_SUCCESS;
        model.hasCrowbar = true;
        model.isWet = true;
        model.loginAttempts = 5;

        Game.save(model);

        GameModel loadedGame = new GameModel();
        Game.load(loadedGame);

        assertEquals(StateID.ANURAG_CHANGE_GRADE_SUCCESS, loadedGame.currentState);
        assertTrue(loadedGame.hasCrowbar);
        assertTrue(loadedGame.isWet);
        assertEquals(5, loadedGame.loginAttempts);

        new File("savegame.txt").delete();
    }
}
