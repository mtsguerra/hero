package viewer;

import gui.GUI;
import model.Hero;

public class HeroViewer implements ElementViewer<Hero> {
    private static final int LOW_HEALTH = 25;

    /**
     * Draws the hero, in red when the health is low.
     * @param hero The hero to draw.
     * @param gui The GUI to draw on.
     */
    @Override
    public void draw(Hero hero, GUI gui) {
        String color = hero.getHealth() < LOW_HEALTH ? "#B71C1C" : "#000000";
        gui.drawCharacter(hero.getPosition(), '@', color);
    }
}