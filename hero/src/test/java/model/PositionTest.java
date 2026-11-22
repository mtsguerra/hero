package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PositionTest {

    @Test
    public void testConstructor() {
        Position position = new Position(3, 5);

        assertEquals(3, position.getX());
        assertEquals(5, position.getY());
    }

    @Test
    public void testEqualsSamePosition() {
        Position p1 = new Position(3, 5);
        Position p2 = new Position(3, 5);

        assertEquals(p1, p2);
    }

    @Test
    public void testEqualsDifferentPosition() {
        Position p1 = new Position(3, 5);
        Position p2 = new Position(4, 5);

        assertNotEquals(p1, p2);
    }

    @Test
    public void testEqualsSameObject() {
        Position p1 = new Position(3, 5);

        assertEquals(p1, p1);
    }

    @Test
    public void testEqualsNull() {
        Position p1 = new Position(3, 5);

        assertNotEquals(null, p1);
    }
}
