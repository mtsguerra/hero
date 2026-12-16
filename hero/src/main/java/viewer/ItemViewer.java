package viewer;

import gui.GUI;
import model.HealthPotion;
import model.Item;

public class ItemViewer implements ElementViewer<Item> {
    /**
     * Draws the item with the symbol of its type.
     * @param item The item to draw.
     * @param gui The GUI to draw on.
     */
    @Override
    public void draw(Item item, GUI gui) {
        switch (item) {
            case HealthPotion potion -> gui.drawCharacter(item.getPosition(), '!', "#FF0000");
            default -> gui.drawCharacter(item.getPosition(), '?', "#FFFFFF");
        }
    }
}