package model.arena;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArenaTest {

    @Test
    public void testConstructor() {
        Arena arena = new Arena("levels/level1.txt");

        assertNotNull(arena);
        assertNotNull(arena.getHero());
        assertTrue(arena.getWidth() > 0);
        assertTrue(arena.getHeight() > 0);
    }

    @Test
    public void testInitialHealth() {
        Arena arena = new Arena("levels/level1.txt");

        assertEquals(100, arena.getHero().getHealth());
    }

    @Test
    public void testCustomInitialHealth() {
        Arena arena = new Arena("levels/level1.txt", 75);

        assertEquals(75, arena.getHero().getHealth());
    }

    @Test
    public void testInitialCounters() {
        Arena arena = new Arena("levels/level1.txt");

        assertEquals(0, arena.getCoinsCollected());
        assertEquals(0, arena.getMonstersKilled());
        assertFalse(arena.isLevelCompleted());
    }
}
