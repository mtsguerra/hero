package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WallTest {

    /**
     * Verifies that a wall is created at the correct position.
     */
    @Test
    public void testConstructor() {
        Wall wall = new Wall(3, 5);

        assertEquals(new Position(3, 5), wall.getPosition());
    }
}
