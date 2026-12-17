package model;

import model.movement.RandomMovement;

import java.util.Random;

public class RandomMonster extends Monster {
    private static final int HEALTH = 20;
    private static final int MIN_DAMAGE = 5;
    private static final int MAX_DAMAGE = 10;

    private final Random random = new Random();

    public RandomMonster(int x, int y) {
        super(x, y, new RandomMovement(), HEALTH, MAX_DAMAGE);
    }

    /**
     * Gets the damage of this hit, random between the minimum and the maximum.
     * @return The damage of the monster for this hit.
     */
    @Override
    public int getDamage() {
        return MIN_DAMAGE + random.nextInt(MAX_DAMAGE - MIN_DAMAGE + 1);
    }
}