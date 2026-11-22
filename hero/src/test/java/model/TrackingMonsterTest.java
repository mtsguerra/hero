package model;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TrackingMonsterTest {

    @Test
    public void testConstructor() {
        Hero hero = new Hero(7, 5);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    @Test
    public void testMoveRight() {
        Hero hero = new Hero(7, 5);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        Position newPosition = monster.move();

        assertEquals(new Position(4, 5), newPosition);
    }

    @Test
    public void testMoveLeft() {
        Hero hero = new Hero(1, 5);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        Position newPosition = monster.move();

        assertEquals(new Position(2, 5), newPosition);
    }

    @Test
    public void testMoveUp() {
        Hero hero = new Hero(3, 1);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        Position newPosition = monster.move();

        assertEquals(new Position(3, 4), newPosition);
    }

    @Test
    public void testMoveDown() {
        Hero hero = new Hero(3, 9);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        Position newPosition = monster.move();

        assertEquals(new Position(3, 6), newPosition);
    }

    @Test
    public void testDominantAxis() {
        Hero hero = new Hero(8, 7);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        Position newPosition = monster.move();

        assertEquals(new Position(4, 5), newPosition);
    }

    @Test
    public void testDraw() {
        Hero hero = new Hero(7, 5);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);
        TextGraphics graphics = mock(TextGraphics.class);

        monster.draw(graphics);

        verify(graphics).putString(new TerminalPosition(3, 5), "T");
    }

    @Test
    public void testTargetUpdatesEverySevenMoves() {
        Hero hero = new Hero(7, 5);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        hero.setPosition(new Position(3, 10));

        for (int i = 0; i < 6; i++) {
            assertEquals(new Position(4, 5), monster.move());
        }

        assertEquals(new Position(3, 6), monster.move());
    }

    @Test
    public void testRandomMovementAtTarget() {
        Hero hero = new Hero(3, 5);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        for (int i = 0; i < 20; i++) {
            Position newPosition = monster.move();

            assertTrue(newPosition.getX() >= 2);
            assertTrue(newPosition.getX() <= 4);

            assertTrue(newPosition.getY() >= 4);
            assertTrue(newPosition.getY() <= 6);
        }
    }
}
