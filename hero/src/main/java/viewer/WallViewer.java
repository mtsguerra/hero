package viewer;

import gui.GUI;
import model.Wall;

public class WallViewer implements ElementViewer<Wall> {
    /**
     * Draws the wall.
     * @param wall The wall to draw.
     * @param gui The GUI to draw on.
     */
    @Override
    public void draw(Wall wall, GUI gui) {
        gui.drawCharacter(wall.getPosition(), '\u2663', "#14521C");
    }
}