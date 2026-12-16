package model;

import model.movement.TrackingMovement;

public class TrackingMonster extends Monster {
    public TrackingMonster(int x, int y, Hero hero) {
        super(x, y, new TrackingMovement(hero));
    }
}