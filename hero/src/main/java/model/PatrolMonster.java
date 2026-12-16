package model;

import model.movement.PatrolMovement;

public class PatrolMonster extends Monster {
    public PatrolMonster(int x, int y) {
        super(x, y, new PatrolMovement());
    }
}