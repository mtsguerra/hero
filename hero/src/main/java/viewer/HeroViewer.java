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
        String color = "#000000";
        if (hero.wasHit()) {
            color = "#FF0000";
        } else if (hero.getHealth() < LOW_HEALTH) {
            color = "#7F0000";
        }
        gui.drawCharacter(hero.getPosition(), '@', color);
    }
}