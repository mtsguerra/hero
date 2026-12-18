package model.arena;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArenaTest {

    /**
     * Verifies that the arena is created with a hero
     * and valid dimensions.
     */
    @Test
    public void testConstructor() {
        Arena arena = new Arena("levels/level1.txt");

        assertNotNull(arena);
        assertNotNull(arena.getHero());
        assertTrue(arena.getWidth() > 0);
        assertTrue(arena.getHeight() > 0);
    }

    /**
     * Verifies that the hero starts with
     * the default health value of 100.
     */
    @Test
    public void testInitialHealth() {
        Arena arena = new Arena("levels/level1.txt");

        assertEquals(100, arena.getHero().getHealth());
    }

    /**
     * Verifies that the arena can initialize
     * the hero with a custom health value.
     */
    @Test
    public void testCustomInitialHealth() {
        Arena arena = new Arena("levels/level1.txt", 75);

        assertEquals(75, arena.getHero().getHealth());
    }

    /**
     * Verifies that the arena starts with zero coins collected,
     * zero monsters killed, and the level not completed.
     */
    @Test
    public void testInitialCounters() {
        Arena arena = new Arena("levels/level1.txt");

        assertEquals(0, arena.getCoinsCollected());
        assertEquals(0, arena.getMonstersKilled());
        assertFalse(arena.isLevelCompleted());
    }
}
