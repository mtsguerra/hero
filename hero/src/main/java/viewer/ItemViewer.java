package viewer;

import gui.GUI;
import model.Armor;
import model.HealthPotion;
import model.Item;
import model.Weapon;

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
            default -> gui.drawCharacter(item.getPosition(), '?', "#FFFFFF");
        }
    }
}