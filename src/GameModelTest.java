
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameModelTest {

    @Test
    public void testStartingState() {
        GameModel model = new GameModel();
        assertEquals(StateID.CLASSROOM_START, model.currentState);
    }

    @Test
    public void testDefaultBooleans() {
        GameModel model = new GameModel();
        assertFalse(model.hasDeskKey);
        assertFalse(model.hasJanitorKey);
        assertFalse(model.hasCrowbar);
        assertFalse(model.isWet);
        assertFalse(model.footInjury);
        assertFalse(model.gradeIsA);
        assertFalse(model.anuragUnlocked);
        assertFalse(model.janitorUnlocked);
    }

    @Test
    public void testLoginAttempts0() {
        GameModel model = new GameModel();
        assertEquals(0, model.loginAttempts);
    }
}
