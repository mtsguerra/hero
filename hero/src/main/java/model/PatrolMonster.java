package model;

import model.movement.PatrolMovement;

public class PatrolMonster extends Monster {
    private static final int HEALTH = 30;
    private static final int DAMAGE = 10;

    public PatrolMonster(int x, int y) {
        super(x, y, new PatrolMovement(), HEALTH, DAMAGE);
    }
}