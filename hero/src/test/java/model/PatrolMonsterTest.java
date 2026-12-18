package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PatrolMonsterTest {

    /**
     * Verifies that the patrol monster is created
     * at the correct initial position.
     */
    @Test
    public void testConstructor() {
        PatrolMonster monster = new PatrolMonster(3, 5);

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    /**
     * Verifies that the patrol monster moves one position
     * to the right when the destination is free.
     */
    @Test
    public void testMoveRight() {
        PatrolMonster monster = new PatrolMonster(3, 5);

        monster.move(position -> true);

        assertEquals(new Position(4, 5), monster.getPosition());
    }

    /**
     * Verifies that the patrol monster reverses direction
     * when its path is blocked.
     */
    @Test
    public void testReverseDirectionWhenBlocked() {
        PatrolMonster monster = new PatrolMonster(3, 5);

        monster.move(position -> position.getX() != 4);

        assertEquals(new Position(2, 5), monster.getPosition());
    }

    /**
     * Verifies that the patrol monster remains in its position
     * when movement is blocked in both directions.
     */
    @Test
    public void testStayWhenBothDirectionsBlocked() {
        PatrolMonster monster = new PatrolMonster(3, 5);

        monster.move(position -> false);

        assertEquals(new Position(3, 5), monster.getPosition());
    }
}

