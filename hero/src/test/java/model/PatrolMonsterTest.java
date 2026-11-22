package model;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PatrolMonsterTest {
    @Test
    public void testConstructor() {
        PatrolMonster monster = new PatrolMonster(3, 5);

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    @Test
    public void testMoveRight() {
        PatrolMonster monster = new PatrolMonster(3, 5);

        Position newPosition = monster.move();

        assertEquals(new Position(4, 5), newPosition);
    }

    @Test
    public void testReverseDirection() {
        PatrolMonster monster = new PatrolMonster(3, 5);

        monster.reverseDirection();

        Position newPosition = monster.move();

        assertEquals(new Position(2, 5), newPosition);
    }

    @Test
    public void testDraw() {
        PatrolMonster monster = new PatrolMonster(3, 5);
        TextGraphics graphics = mock(TextGraphics.class);

        monster.draw(graphics);

        verify(graphics).putString(new TerminalPosition(3, 5), "P");
    }
}
