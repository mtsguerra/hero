package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StairsTest {
    @Test
    public void testConstructor() {
        Stairs stairs = new Stairs(3, 5);

        assertEquals(new Position(3, 5), stairs.getPosition());
        assertFalse(stairs.isOpen());
    }

    @Test
    public void testSetOpenTrue() {
        Stairs stairs = new Stairs(3, 5);

        stairs.setOpen(true);

        assertTrue(stairs.isOpen());
    }

    @Test
    public void testSetOpenFalse() {
        Stairs stairs = new Stairs(3, 5);

        stairs.setOpen(true);
        stairs.setOpen(false);

        assertFalse(stairs.isOpen());
    }

    @Test
    public void testInitialState() {
        Stairs stairs1 = new Stairs(3, 5);
        Stairs stairs2 = new Stairs(7, 9);

        assertFalse(stairs1.isOpen());
        assertFalse(stairs2.isOpen());
    }
}
