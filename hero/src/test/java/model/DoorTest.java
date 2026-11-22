package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DoorTest {
    @Test
    public void testConstructor() {
        Door door = new Door(3, 5);

        assertEquals(new Position(3, 5), door.getPosition());
        assertFalse(door.isOpen());
    }

    @Test
    public void testSetOpenTrue() {
        Door door = new Door(3, 5);

        door.setOpen(true);

        assertTrue(door.isOpen());
    }

    @Test
    public void testSetOpenFalse() {
        Door door = new Door(3, 5);

        door.setOpen(true);
        door.setOpen(false);

        assertFalse(door.isOpen());
    }

    @Test
    public void testInitialState() {
        Door door1 = new Door(3, 5);
        Door door2 = new Door(7, 9);

        assertFalse(door1.isOpen());
        assertFalse(door2.isOpen());
    }
}
