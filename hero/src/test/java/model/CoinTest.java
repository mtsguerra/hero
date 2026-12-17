package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CoinTest {

    @Test
    public void testConstructor() {
        Coin coin = new Coin(3, 5);

        assertEquals(new Position(3, 5), coin.getPosition());
    }
}
