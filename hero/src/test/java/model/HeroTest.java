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

    @Test
    public void testIncreaseAttackPower() {
        Hero hero = new Hero(3, 5);

        hero.increaseAttackPower(5);

        assertEquals(15, hero.getAttackPower());
    }

    @Test
    public void testReceiveHitWithDefense() {
        Hero hero = new Hero(3, 5);
        hero.increaseDefense(4);

        int damageTaken = hero.receiveHit(10);

        assertEquals(6, damageTaken);
        assertEquals(94, hero.getHealth());
        assertTrue(hero.wasHit());
    }

    @Test
    public void testReceiveHitMinimumDamage() {
        Hero hero = new Hero(3, 5);
        hero.increaseDefense(20);

        int damageTaken = hero.receiveHit(10);

        assertEquals(1, damageTaken);
        assertEquals(99, hero.getHealth());
    }

    @Test
    public void testClearHit() {
        Hero hero = new Hero(3, 5);

        hero.receiveHit(10);
        assertTrue(hero.wasHit());

        hero.clearHit();

        assertFalse(hero.wasHit());
    }

    @Test
    public void testUsePotion() {
        Hero hero = new Hero(3, 5);
        hero.decreaseHealth(50);
        hero.addPotion();

        hero.usePotion();

        assertEquals(80, hero.getHealth());
        assertEquals(0, hero.getPotions());
    }

    @Test
    public void testHealCannotExceedMaxHealth() {
        Hero hero = new Hero(3, 5);
        hero.decreaseHealth(10);

        hero.heal(30);

        assertEquals(100, hero.getHealth());
        assertTrue(hero.isHealthFull());
    }

    @Test
    public void testGiveKey() {
        Hero hero = new Hero(3, 5);

        assertFalse(hero.hasKey());

        hero.giveKey();

        assertTrue(hero.hasKey());
    }

    @Test
    public void testCopyStatsFrom() {
        Hero previousHero = new Hero(3, 5);
        previousHero.setHealth(70);
        previousHero.increaseAttackPower(5);
        previousHero.increaseDefense(3);
        previousHero.addPotion();

        Hero nextHero = new Hero(1, 1);
        nextHero.copyStatsFrom(previousHero);

        assertEquals(70, nextHero.getHealth());
        assertEquals(15, nextHero.getAttackPower());
        assertEquals(3, nextHero.getDefense());
        assertEquals(1, nextHero.getPotions());
        assertEquals(new Position(1, 1), nextHero.getPosition());
    }
}
