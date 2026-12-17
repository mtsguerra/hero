package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WallTest {

    @Test
    public void testConstructor() {
        Wall wall = new Wall(3, 5);

        assertEquals(new Position(3, 5), wall.getPosition());
    }
}
