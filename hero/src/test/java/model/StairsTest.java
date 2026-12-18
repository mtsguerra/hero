package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StairsTest {

    /**
     * Verifies that the stairs are created
     * at the correct initial position.
     */
    @Test
    public void testConstructor() {
        Stairs stairs = new Stairs(3, 5);

        assertEquals(new Position(3, 5), stairs.getPosition());
    }

    /**
     * Verifies that the position of the stairs
     * can be updated correctly.
     */
    @Test
    public void testSetPosition() {
        Stairs stairs = new Stairs(3, 5);

        stairs.setPosition(new Position(7, 9));

        assertEquals(new Position(7, 9), stairs.getPosition());
    }
}
