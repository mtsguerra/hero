package model;

import model.movement.RandomMovement;

import java.util.Random;

public class RandomMonster extends Monster {
    private static final int HEALTH = 20;
    private static final int MIN_DAMAGE = 5;
    private static final int MAX_DAMAGE = 10;

    private final Random random;

    public RandomMonster(int x, int y) {
        this(x, y, new Random());
    }

    /**
     * Generates a random monster with the given source of randomness,
     * used for its moves and for the damage of each hit.
     * @param x The x of the monster.
     * @param y The y of the monster.
     * @param random The source of randomness.
     */
    public RandomMonster(int x, int y, Random random) {
        super(x, y, new RandomMovement(random), HEALTH, MAX_DAMAGE);
        this.random = random;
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