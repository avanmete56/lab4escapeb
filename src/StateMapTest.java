
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StateMapTest {

    @Test
    public void testAllStatesMapped() {
        GameModel model = new GameModel();
        StateMap map = new StateMap(model);

        for (StateID id : StateID.values()) {
            assertNotNull(map.get(id), "Missing mapping for: " + id);
        }
    }
}
