package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CoinTest {

    /**
     * Verifies that a coin is created at the correct position.
     */
    @Test
    public void testConstructor() {
        Coin coin = new Coin(3, 5);

        assertEquals(new Position(3, 5), coin.getPosition());
    }
}
