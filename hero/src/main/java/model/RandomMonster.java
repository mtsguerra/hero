package model;

import model.movement.RandomMovement;

public class RandomMonster extends Monster {
    public RandomMonster(int x, int y) {
        super(x, y, new RandomMovement());
    }
}