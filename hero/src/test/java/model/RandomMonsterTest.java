package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RandomMonsterTest {

    /**
     * Verifies that the random monster is created
     * at the correct initial position.
     */
    @Test
    public void testConstructor() {
        RandomMonster monster = new RandomMonster(3, 5);

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    /**
     * Verifies that a random movement does not move
     * the monster more than one position along each axis.
     */
    @Test
    public void testMovementStaysNearInitialPosition() {
        RandomMonster monster = new RandomMonster(3, 5);

        monster.move(position -> true);

        Position newPosition = monster.getPosition();

        assertTrue(Math.abs(newPosition.getX() - 3) <= 1);
        assertTrue(Math.abs(newPosition.getY() - 5) <= 1);
    }

    /**
     * Verifies that the random monster remains in its position
     * when all possible movements are blocked.
     */
    @Test
    public void testMovementWhenAllPositionsBlocked() {
        RandomMonster monster = new RandomMonster(3, 5);

        monster.move(position -> false);

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    /**
     * Verifies that the random monster remains at its position
     * when only its current position is considered valid.
     */
    @Test
    public void testMovementToOnlyAllowedPosition() {
        RandomMonster monster = new RandomMonster(3, 5);

        monster.move(position -> position.equals(new Position(3, 5)));

        assertEquals(new Position(3, 5), monster.getPosition());
    }

}
