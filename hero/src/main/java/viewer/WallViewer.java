package viewer;

import gui.GUI;
import model.Wall;

public class WallViewer implements ElementViewer<Wall> {
    @Override
    public void draw(Wall wall, GUI gui) {
        gui.drawCharacter(wall.getPosition(), '#', "#582f0e");
    }
}