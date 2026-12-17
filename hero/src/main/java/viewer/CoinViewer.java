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
        draw(coin, gui, Palette.forLevel(0));
    }

    /**
     * Draws the coin in the colour of the given palette.
     * @param coin The coin to draw.
     * @param gui The GUI to draw on.
     * @param palette The colours of the level.
     */
    public void draw(Coin coin, GUI gui, Palette palette) {
        gui.drawCharacter(coin.getPosition(), 'O', palette.coin());
    }
}