package viewer;

import gui.GUI;
import model.Hero;

public class HeroViewer implements ElementViewer<Hero> {
    @Override
    public void draw(Hero hero, GUI gui) {
        gui.drawCharacter(hero.getPosition(), 'X', "#04471c");
    }
}