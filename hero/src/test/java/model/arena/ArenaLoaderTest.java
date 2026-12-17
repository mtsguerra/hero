package model.arena;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class ArenaLoaderTest {

    @Test
    public void testLevelDimensions() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertEquals(40, loader.getWidth());
        assertEquals(20, loader.getHeight());
    }

    @Test
    public void testHeroPosition() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertEquals(new model.Position(1, 1), loader.getHero().getPosition());
    }

    @Test
    public void testCoins() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertEquals(5, loader.getCoins().size());
    }

    @Test
    public void testMonsters() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertEquals(4, loader.getMonsters().size());
    }

    @Test
    public void testStairs() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertNotNull(loader.getStairs());
        assertEquals(new model.Position(24, 18),
                loader.getStairs().getPosition());
    }

    @Test
    public void testWalls() throws IOException {
        ArenaLoader loader = new ArenaLoader("levels/level1.txt");

        assertFalse(loader.getWalls().isEmpty());

        assertTrue(loader.getWallGrid()[0][0]);
        assertTrue(loader.getWallGrid()[39][0]);

        assertFalse(loader.getWallGrid()[1][1]);
    }

    @Test
    public void testMissingLevel() {
        assertThrows(IOException.class, () -> {
            new ArenaLoader("levels/nonexistent.txt");
        });
    }
}