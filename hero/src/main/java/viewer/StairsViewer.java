package viewer;

import gui.GUI;
import model.Stairs;

public class StairsViewer implements ElementViewer<Stairs> {
    /**
     * Draws the stairs as unlocked.
     * @param stairs The stairs to draw.
     * @param gui The GUI to draw on.
     */
    @Override
    public void draw(Stairs stairs, GUI gui) {
        draw(stairs, gui, true);
    }

    /**
     * Draws the stairs, grey while they are locked and pink once the hero has the key.
     * @param stairs The stairs to draw.
     * @param gui The GUI to draw on.
     * @param unlocked True if the hero can already use the stairs.
     */
    public void draw(Stairs stairs, GUI gui, boolean unlocked) {
        gui.drawCharacter(stairs.getPosition(), '\u2261', unlocked ? "#AD1457" : "#616161");
    }
}