package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AmbushMonsterTest {

    /**
     * Verifies that the ambush monster is created with the correct
     * position, damage, and initial state.
     */
    @Test
    public void testConstructor() {
        Hero hero = new Hero(10, 5);
        AmbushMonster monster = new AmbushMonster(3, 5, hero);

        assertEquals(new Position(3, 5), monster.getPosition());
        assertFalse(monster.isRevealed());
        assertEquals(15, monster.getDamage());
        assertFalse(monster.isDead());
    }

    /**
     * Verifies that the ambush monster remains hidden
     * when the hero is outside its sight radius.
     */
    @Test
    public void testNotRevealedWhenHeroIsFarAway() {
        Hero hero = new Hero(10, 5);
        AmbushMonster monster = new AmbushMonster(3, 5, hero);

        monster.move(position -> true);

        assertFalse(monster.isRevealed());
    }

    /**
     * Verifies that the ambush monster reveals itself
     * when the hero enters its sight radius.
     */
    @Test
    public void testRevealedWhenHeroIsWithinSightRadius() {
        Hero hero = new Hero(8, 5);
        AmbushMonster monster = new AmbushMonster(3, 5, hero);

        monster.move(position -> true);

        assertTrue(monster.isRevealed());
    }

    /**
     * Verifies that the ambush monster remains hidden
     * when the hero is just outside its sight radius.
     */
    @Test
    public void testNotRevealedJustOutsideSightRadius() {
        Hero hero = new Hero(9, 5);
        AmbushMonster monster = new AmbushMonster(3, 5, hero);

        monster.move(position -> true);

        assertFalse(monster.isRevealed());
    }

    /**
     * Verifies that the ambush monster remains revealed
     * after detecting the hero, even if the hero moves away.
     */
    @Test
    public void testRemainsRevealedWhenHeroMovesAway() {
        Hero hero = new Hero(8, 5);
        AmbushMonster monster = new AmbushMonster(3, 5, hero);

        monster.move(position -> true);

        assertTrue(monster.isRevealed());

        hero.setPosition(new Position(20, 20));

        monster.move(position -> true);

        assertTrue(monster.isRevealed());
    }

    /**
     * Verifies that the ambush monster survives the first hit
     * and dies when its health reaches zero.
     */
    @Test
    public void testTakesDamageAndDies() {
        Hero hero = new Hero(10, 5);
        AmbushMonster monster = new AmbushMonster(3, 5, hero);

        monster.takeDamage(15);
        assertFalse(monster.isDead());

        monster.takeDamage(15);
        assertTrue(monster.isDead());
    }
}

