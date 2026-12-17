package viewer;

import gui.GUI;
import model.*;

public class MonsterViewer implements ElementViewer<Monster> {
    /**
     * Draws the monster.
     * @param monster The monster to draw.
     * @param gui The GUI to draw on.
     */
    @Override
    public void draw(Monster monster, GUI gui) {
        char c = switch (monster) {
            case PatrolMonster p -> 'P';
            case RandomMonster r -> 'R';
            case TrackingMonster t -> 'T';
            case AmbushMonster a -> a.isRevealed() ? 'T' : 'P';
            default -> 'M';
        };
        String color = switch (monster) {
            case PatrolMonster p -> "#0000FF";
            case RandomMonster r -> "#800080";
            case TrackingMonster t -> "#C84B00";
            case AmbushMonster a -> a.isRevealed() ? "#C84B00" : "#0000FF";
            default -> "#000000";
        };
        gui.drawCharacter(monster.getPosition(), c, color);
    }
}