package viewer;

import gui.GUI;
import model.Door;

public class DoorViewer implements ElementViewer<Door> {
    @Override
    public void draw(Door door, GUI gui) {
        // stays hidden until all coins are collected
        if (!door.isOpen()) return;
        gui.drawCharacter(door.getPosition(), 'D', "#00FFFF");
    }
}