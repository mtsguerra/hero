package viewer;

import gui.GUI;
import model.Hero;

public class HeroViewer implements ElementViewer<Hero> {
    /**
     * Draws the hero.
     * @param hero The hero to draw.
     * @param gui The GUI to draw on.
     */
    @Override
    public void draw(Hero hero, GUI gui) {
        gui.drawCharacter(hero.getPosition(), 'X', "#04471c");
    }
}