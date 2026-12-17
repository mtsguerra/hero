package viewer;

import gui.GUI;
import model.Armor;
import model.HealthPotion;
import model.Item;
import model.Weapon;
import model.Key;

public class ItemViewer implements ElementViewer<Item> {
    /**
     * Draws the item with the symbol of its type.
     * @param item The item to draw.
     * @param gui The GUI to draw on.
     */
    @Override
    public void draw(Item item, GUI gui) {
        switch (item) {
            case HealthPotion potion -> gui.drawCharacter(item.getPosition(), '\u2665', "#FF0000");
            case Weapon weapon -> gui.drawCharacter(item.getPosition(), '\u2020', "#1F2933");
            case Armor armor -> gui.drawCharacter(item.getPosition(), '\u03A6', "#006064");
            case Key key -> gui.drawCharacter(item.getPosition(), '\u2666', "#7B1FA2");
            default -> gui.drawCharacter(item.getPosition(), '?', "#FFFFFF");
        }
    }
}