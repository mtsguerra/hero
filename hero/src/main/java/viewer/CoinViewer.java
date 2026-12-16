package viewer;

import gui.GUI;
import model.Coin;

public class CoinViewer implements ElementViewer<Coin> {
    @Override
    public void draw(Coin coin, GUI gui) {
        gui.drawCharacter(coin.getPosition(), 'O', "#ffff3f");
    }
}