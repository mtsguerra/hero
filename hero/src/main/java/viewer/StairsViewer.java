package viewer;

import gui.GUI;
import model.Stairs;

public class StairsViewer implements ElementViewer<Stairs> {
    /**
     * Draws the stairs.
     * @param stairs The stairs to draw.
     * @param gui The GUI to draw on.
     */
    @Override
    public void draw(Stairs stairs, GUI gui) {
        gui.drawCharacter(stairs.getPosition(), '\u2261', "#AD1457");
    }
}