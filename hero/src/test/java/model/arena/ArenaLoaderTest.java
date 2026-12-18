package model.arena;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class ArenaLoaderTest {

    /**
     * Verifies that the first level is loaded with
     * the correct width and height.
     */
    @Test
    public void testLevelDimensions() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertEquals(50, loader.getWidth());
        assertEquals(24, loader.getHeight());
    }

    /**
     * Verifies that the hero is loaded
     * at the correct starting position.
     */
    @Test
    public void testHeroPosition() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertEquals(new model.Position(1, 1), loader.getHero().getPosition());
    }

    /**
     * Verifies that all coins in the first level are loaded.
     */
    @Test
    public void testCoins() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertEquals(7, loader.getCoins().size());
    }

    /**
     * Verifies that all monsters in the first level are loaded.
     */
    @Test
    public void testMonsters() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertEquals(7, loader.getMonsters().size());
    }

    /**
     * Verifies that the stairs are loaded
     * at the correct position in the first level.
     */
    @Test
    public void testStairs() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertNotNull(loader.getStairs());
        assertEquals(new model.Position(37, 8),
                loader.getStairs().getPosition());
    }

    /**
     * Verifies that the level contains walls
     * and that the wall grid correctly identifies
     * blocked and free positions.
     */
    @Test
    public void testWalls() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertFalse(loader.getWalls().isEmpty());

        assertTrue(loader.getWallGrid()[0][0]);
        assertTrue(loader.getWallGrid()[39][0]);

        assertFalse(loader.getWallGrid()[1][1]);
    }

    /**
     * Verifies that loading a nonexistent level
     * throws an IOException.
     */
    @Test
    public void testMissingLevel() {
        assertThrows(IOException.class, () -> {
            new ArenaLoader("levels/nonexistent.txt");
        });
    }
}