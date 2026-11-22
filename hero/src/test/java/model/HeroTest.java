package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HeroTest {
    @Test
    public void testConstructor() {
        Hero hero = new Hero(3, 5);

        assertEquals(new Position(3, 5), hero.getPosition());
        assertEquals(100, hero.getHealth());
    }

    @Test
    public void testMoveUp() {
        Hero hero = new Hero(3, 5);

        assertEquals(new Position(3, 4), hero.moveUp());
    }

    @Test
    public void testMoveDown() {
        Hero hero = new Hero(3, 5);

        assertEquals(new Position(3, 6), hero.moveDown());
    }

    @Test
    public void testMoveLeft() {
        Hero hero = new Hero(3, 5);

        assertEquals(new Position(2, 5), hero.moveLeft());
    }

    @Test
    public void testMoveRight() {
        Hero hero = new Hero(3, 5);

        assertEquals(new Position(4, 5), hero.moveRight());
    }

    @Test
    public void testDecreaseHealth() {
        Hero hero = new Hero(3, 5);

        hero.decreaseHealth(30);

        assertEquals(70, hero.getHealth());
    }

    @Test
    public void testHealthCannotBeNegative() {
        Hero hero = new Hero(3, 5);

        hero.decreaseHealth(150);

        assertEquals(0, hero.getHealth());
    }

    @Test
    public void testIsDead() {
        Hero hero = new Hero(3, 5);

        assertFalse(hero.isDead());

        hero.decreaseHealth(100);

        assertTrue(hero.isDead());
    }

    @Test
    public void testSetHealth() {
        Hero hero = new Hero(3, 5);

        hero.setHealth(50);

        assertEquals(50, hero.getHealth());
    }
}
