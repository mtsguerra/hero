package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PatrolMonsterTest {

    @Test
    public void testConstructor() {
        PatrolMonster monster = new PatrolMonster(3, 5);

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    @Test
    public void testMoveRight() {
        PatrolMonster monster = new PatrolMonster(3, 5);

        monster.move(position -> true);

        assertEquals(new Position(4, 5), monster.getPosition());
    }

    @Test
    public void testReverseDirectionWhenBlocked() {
        PatrolMonster monster = new PatrolMonster(3, 5);

        monster.move(position -> position.getX() != 4);

        assertEquals(new Position(2, 5), monster.getPosition());
    }

    @Test
    public void testStayWhenBothDirectionsBlocked() {
        PatrolMonster monster = new PatrolMonster(3, 5);

        monster.move(position -> false);

        assertEquals(new Position(3, 5), monster.getPosition());
    }
}

