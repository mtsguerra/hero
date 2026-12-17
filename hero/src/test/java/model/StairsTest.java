package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StairsTest {
    @Test
    public void testConstructor() {
        Stairs stairs = new Stairs(3, 5);

        assertEquals(new Position(3, 5), stairs.getPosition());
    }

    @Test
    public void testSetPosition() {
        Stairs stairs = new Stairs(3, 5);

        stairs.setPosition(new Position(7, 9));

        assertEquals(new Position(7, 9), stairs.getPosition());
    }
}
