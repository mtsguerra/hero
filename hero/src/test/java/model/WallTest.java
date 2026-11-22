package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import static org.mockito.Mockito.*;

public class WallTest {
    @Test
    public void testConstructor() {
        Wall wall = new Wall(3, 5);

        assertEquals(new Position(3, 5), wall.getPosition());
    }

    @Test
    public void testDraw() {
        Wall wall = new Wall(3, 5);
        TextGraphics graphics = mock(TextGraphics.class);

        wall.draw(graphics);

        verify(graphics).putString(new TerminalPosition(3, 5), "#");
    }
}