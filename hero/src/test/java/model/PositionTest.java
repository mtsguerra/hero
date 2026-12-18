package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PositionTest {

    /**
     * Verifies that a position is created with
     * the correct X and Y coordinates.
     */
    @Test
    public void testConstructor() {
        Position position = new Position(3, 5);

        assertEquals(3, position.getX());
        assertEquals(5, position.getY());
    }

    /**
     * Verifies that two positions with the same
     * coordinates are considered equal.
     */
    @Test
    public void testEqualsSamePosition() {
        Position p1 = new Position(3, 5);
        Position p2 = new Position(3, 5);

        assertEquals(p1, p2);
    }

    /**
     * Verifies that positions with different
     * coordinates are not considered equal.
     */
    @Test
    public void testEqualsDifferentPosition() {
        Position p1 = new Position(3, 5);
        Position p2 = new Position(4, 5);

        assertNotEquals(p1, p2);
    }

    /**
     * Verifies that a position is equal to itself.
     */
    @Test
    public void testEqualsSameObject() {
        Position p1 = new Position(3, 5);

        assertEquals(p1, p1);
    }

    /**
     * Verifies that a position is not equal to null.
     */
    @Test
    public void testEqualsNull() {
        Position p1 = new Position(3, 5);

        assertNotEquals(null, p1);
    }
}
