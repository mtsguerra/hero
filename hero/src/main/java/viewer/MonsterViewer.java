package viewer;

import gui.GUI;
import model.Monster;
import model.PatrolMonster;
import model.RandomMonster;
import model.TrackingMonster;

public class MonsterViewer implements ElementViewer<Monster> {
    @Override
    public void draw(Monster monster, GUI gui) {
        char c = switch (monster) {
            case PatrolMonster p -> 'P';
            case RandomMonster r -> 'R';
            case TrackingMonster t -> 'T';
            default -> 'M';
        };
        String color = switch (monster) {
            case PatrolMonster p -> "#0000FF";
            case RandomMonster r -> "#800080";
            case TrackingMonster t -> "#FF8800";
            default -> "#000000";
        };
        gui.drawCharacter(monster.getPosition(), c, color);
    }
}