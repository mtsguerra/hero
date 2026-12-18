package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HeroTest {

    /**
     * Verifies that the hero is created with the correct
     * position and initial health.
     */
    @Test
    public void testConstructor() {
        Hero hero = new Hero(3, 5);

        assertEquals(new Position(3, 5), hero.getPosition());
        assertEquals(100, hero.getHealth());
    }

    /**
     * Verifies that the hero moves one position upwards.
     */
    @Test
    public void testMoveUp() {
        Hero hero = new Hero(3, 5);

        assertEquals(new Position(3, 4), hero.moveUp());
    }


    /**
     * Verifies that the hero moves one position downwards.
     */
    @Test
    public void testMoveDown() {
        Hero hero = new Hero(3, 5);

        assertEquals(new Position(3, 6), hero.moveDown());
    }

    /**
     * Verifies that the hero moves one position to the left.
     */
    @Test
    public void testMoveLeft() {
        Hero hero = new Hero(3, 5);

        assertEquals(new Position(2, 5), hero.moveLeft());
    }

    /**
     * Verifies that the hero moves one position to the right.
     */
    @Test
    public void testMoveRight() {
        Hero hero = new Hero(3, 5);

        assertEquals(new Position(4, 5), hero.moveRight());
    }

    /**
     * Verifies that taking damage decreases the hero's health.
     */
    @Test
    public void testDecreaseHealth() {
        Hero hero = new Hero(3, 5);

        hero.decreaseHealth(30);

        assertEquals(70, hero.getHealth());
    }

    /**
     * Verifies that the hero's health cannot become negative.
     */
    @Test
    public void testHealthCannotBeNegative() {
        Hero hero = new Hero(3, 5);

        hero.decreaseHealth(150);

        assertEquals(0, hero.getHealth());
    }

    /**
     * Verifies that the hero is considered dead when health reaches zero.
     */
    @Test
    public void testIsDead() {
        Hero hero = new Hero(3, 5);

        assertFalse(hero.isDead());

        hero.decreaseHealth(100);

        assertTrue(hero.isDead());
    }

    /**
     * Verifies that the hero's health can be set to a specific value.
     */
    @Test
    public void testSetHealth() {
        Hero hero = new Hero(3, 5);

        hero.setHealth(50);

        assertEquals(50, hero.getHealth());
    }

    /**
     * Verifies that increasing attack power updates the hero's damage.
     */
    @Test
    public void testIncreaseAttackPower() {
        Hero hero = new Hero(3, 5);

        hero.increaseAttackPower(5);

        assertEquals(15, hero.getAttackPower());
    }

    /**
     * Verifies that defense reduces incoming damage
     * and that the hero is marked as hit.
     */
    @Test
    public void testReceiveHitWithDefense() {
        Hero hero = new Hero(3, 5);
        hero.increaseDefense(4);

        int damageTaken = hero.receiveHit(10);

        assertEquals(6, damageTaken);
        assertEquals(94, hero.getHealth());
        assertTrue(hero.wasHit());
    }

    /**
     * Verifies that the hero takes at least one damage
     * even when defense exceeds the incoming attack.
     */
    @Test
    public void testReceiveHitMinimumDamage() {
        Hero hero = new Hero(3, 5);
        hero.increaseDefense(20);

        int damageTaken = hero.receiveHit(10);

        assertEquals(1, damageTaken);
        assertEquals(99, hero.getHealth());
    }

    /**
     * Verifies that the hit indicator can be reset after an attack.
     */
    @Test
    public void testClearHit() {
        Hero hero = new Hero(3, 5);

        hero.receiveHit(10);
        assertTrue(hero.wasHit());

        hero.clearHit();

        assertFalse(hero.wasHit());
    }

    /**
     * Verifies that using a potion restores health
     * and decreases the number of available potions.
     */
    @Test
    public void testUsePotion() {
        Hero hero = new Hero(3, 5);
        hero.decreaseHealth(50);
        hero.addPotion();

        hero.usePotion();

        assertEquals(80, hero.getHealth());
        assertEquals(0, hero.getPotions());
    }

    /**
     * Verifies that healing cannot exceed the hero's maximum health.
     */
    @Test
    public void testHealCannotExceedMaxHealth() {
        Hero hero = new Hero(3, 5);
        hero.decreaseHealth(10);

        hero.heal(30);

        assertEquals(100, hero.getHealth());
        assertTrue(hero.isHealthFull());
    }

    /**
     * Verifies that the hero receives and keeps a key.
     */
    @Test
    public void testGiveKey() {
        Hero hero = new Hero(3, 5);

        assertFalse(hero.hasKey());

        hero.giveKey();

        assertTrue(hero.hasKey());
    }

    /**
     * Verifies that the hero's health, attack, defense and potions
     * are copied to the next hero without changing its position.
     */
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
