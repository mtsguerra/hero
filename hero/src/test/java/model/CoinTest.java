package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import static org.mockito.Mockito.*;

public class CoinTest {
    @Test
    public void testConstructor() {
        Coin coin = new Coin(3, 5);

        assertEquals(new Position(3, 5), coin.getPosition());
    }

    @Test
    public void testDraw() {
        Coin coin = new Coin(3, 5);
        TextGraphics graphics = mock(TextGraphics.class);

        coin.draw(graphics);

        verify(graphics).putString(new TerminalPosition(3, 5), "O");
    }
}
