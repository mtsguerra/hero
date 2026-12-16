package viewer;

import gui.GUI;
import model.Coin;

public class CoinViewer implements ElementViewer<Coin> {
    /**
     * Draws the coin.
     * @param coin The coin to draw.
     * @param gui The GUI to draw on.
     */
    @Override
    public void draw(Coin coin, GUI gui) {
        gui.drawCharacter(coin.getPosition(), 'O', "#ffff3f");
    }
}