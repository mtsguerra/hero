package viewer;

import gui.GUI;
import model.Door;

public class DoorViewer implements ElementViewer<Door> {
    /**
     * Draws the door.
     * @param door The door to draw.
     * @param gui The GUI to draw on.
     */
    @Override
    public void draw(Door door, GUI gui) {
        // stays hidden until all coins are collected
        if (!door.isOpen()) return;
        gui.drawCharacter(door.getPosition(), '\u2261', "#AD1457");
    }
}