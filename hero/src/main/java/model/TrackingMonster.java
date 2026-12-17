package model;

import model.movement.TrackingMovement;

public class TrackingMonster extends Monster {
    private static final int HEALTH = 40;
    private static final int DAMAGE = 12;

    public TrackingMonster(int x, int y, Hero hero) {
        super(x, y, new TrackingMovement(hero), HEALTH, DAMAGE);
    }
}