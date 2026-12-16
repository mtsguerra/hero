package model;

import java.util.Random;

public class RandomMonster extends Monster {
    private final Random random = new Random();

    public RandomMonster(int x, int y) {
        super(x, y);
    }

    @Override
    public Position move() {
        int dx = random.nextInt(3) - 1;
        int dy = random.nextInt(3) - 1;
        return new Position(getPosition().getX() + dx, getPosition().getY() + dy);
    }
}