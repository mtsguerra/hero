package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TrackingMonsterTest {

    /**
     * Verifies that the tracking monster is created
     * at the correct initial position.
     */
    @Test
    public void testConstructor() {
        Hero hero = new Hero(7, 5);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    /**
     * Verifies that the tracking monster moves horizontally
     * towards the hero when both are on the same row.
     */
    @Test
    public void testMoveTowardsHeroHorizontally() {
        Hero hero = new Hero(7, 5);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        monster.move(position -> true);

        assertEquals(new Position(4, 5), monster.getPosition());
    }

    /**
     * Verifies that the tracking monster moves vertically
     * towards the hero when both are in the same column.
     */
    @Test
    public void testMoveTowardsHeroVertically() {
        Hero hero = new Hero(3, 8);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        monster.move(position -> true);

        assertEquals(new Position(3, 6), monster.getPosition());
    }

    /**
     * Verifies that the tracking monster prioritizes
     * the axis with the greatest distance to the hero.
     */
    @Test
    public void testMoveTowardsHeroOnDominantAxis() {
        Hero hero = new Hero(7, 6);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        monster.move(position -> true);

        assertEquals(new Position(4, 5), monster.getPosition());
    }

    /**
     * Verifies that the tracking monster moves towards
     * a hero located in the negative X and Y directions.
     */
    @Test
    public void testMoveTowardsHeroWithNegativeCoordinates() {
        Hero hero = new Hero(1, 2);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        monster.move(position -> true);

        assertEquals(new Position(3, 4), monster.getPosition());
    }

    /**
     * Verifies that the tracking monster remains in its position
     * when all possible movements are blocked.
     */
    @Test
    public void testDoesNotMoveWhenBlocked() {
        Hero hero = new Hero(7, 5);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        monster.move(position -> false);

        assertEquals(new Position(3, 5), monster.getPosition());
    }

    /**
     * Verifies that the tracking monster updates its target
     * to the hero's current position on the seventh move.
     */
    @Test
    public void testTargetUpdatedEverySevenMoves() {
        Hero hero = new Hero(7, 5);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        hero.setPosition(new Position(3, 9));

        // The monster remembers the hero's original position
        for (int i = 0; i < 6; i++) {
            monster.move(position -> false);
        }

        assertEquals(new Position(3, 5), monster.getPosition());

        // On the seventh move, the target is updated
        monster.move(position -> true);

        assertEquals(new Position(3, 6), monster.getPosition());
    }

    /**
     * Verifies that the tracking monster continues moving
     * towards the hero over multiple consecutive moves.
     */
    @Test
    public void testMultipleMovesTowardsHero() {
        Hero hero = new Hero(7, 5);
        TrackingMonster monster = new TrackingMonster(3, 5, hero);

        monster.move(position -> true);
        monster.move(position -> true);
        monster.move(position -> true);

        assertEquals(new Position(6, 5), monster.getPosition());
    }
}
