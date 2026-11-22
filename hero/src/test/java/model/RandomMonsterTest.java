package model;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RandomMonsterTest {
    @Test
    public void testConstructor() {
        RandomMonster monster = new RandomMonster(3, 5);

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    @Test
    public void testMoveWithinBounds() {
        RandomMonster monster = new RandomMonster(3, 5);

        for (int i = 0; i < 100; i++) {
            Position newPosition = monster.move();

            assertTrue(newPosition.getX() >= 2);
            assertTrue(newPosition.getX() <= 4);

            assertTrue(newPosition.getY() >= 4);
            assertTrue(newPosition.getY() <= 6);
        }
    }

    @Test
    public void testMoveDoesNotChangePosition() {
        RandomMonster monster = new RandomMonster(3, 5);

        monster.move();

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    @Test
    public void testDraw() {
        RandomMonster monster = new RandomMonster(3, 5);
        TextGraphics graphics = mock(TextGraphics.class);

        monster.draw(graphics);

        verify(graphics).putString(new TerminalPosition(3, 5), "R");
    }
}
