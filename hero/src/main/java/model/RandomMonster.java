package model;

import model.movement.RandomMovement;

public class RandomMonster extends Monster {
    private static final int HEALTH = 20;
    private static final int DAMAGE = 5;

    public RandomMonster(int x, int y) {
        super(x, y, new RandomMovement(), HEALTH, DAMAGE);
    }
}