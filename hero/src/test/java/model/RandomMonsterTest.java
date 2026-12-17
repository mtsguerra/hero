package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RandomMonsterTest {

    @Test
    public void testConstructor() {
        RandomMonster monster = new RandomMonster(3, 5);

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    @Test
    public void testMovementStaysNearInitialPosition() {
        RandomMonster monster = new RandomMonster(3, 5);

        monster.move(position -> true);

        Position newPosition = monster.getPosition();

        assertTrue(Math.abs(newPosition.getX() - 3) <= 1);
        assertTrue(Math.abs(newPosition.getY() - 5) <= 1);
    }
    
    @Test
    public void testMovementWhenAllPositionsBlocked() {
        RandomMonster monster = new RandomMonster(3, 5);

        monster.move(position -> false);

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    @Test
    public void testMovementToOnlyAllowedPosition() {
        RandomMonster monster = new RandomMonster(3, 5);

        monster.move(position -> position.equals(new Position(3, 5)));

        assertEquals(new Position(3, 5), monster.getPosition());
    }

}
