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
        draw(wall, gui, Palette.forLevel(0));
    }

    /**
     * Draws the wall as a tree, in the colours of the given palette.
     * @param wall The wall to draw.
     * @param gui The GUI to draw on.
     * @param palette The colours to use.
     */
    public void draw(Wall wall, GUI gui, Palette palette) {
        int x = wall.getPosition().getX();
        int y = wall.getPosition().getY();
        boolean pine = Math.floorMod((x * 73856093) ^ (y * 19349663), 4) == 0;
        gui.drawCharacter(wall.getPosition(), pine ? '\u2660' : '\u2663',
                pine ? palette.pine() : palette.tree());
    }
}