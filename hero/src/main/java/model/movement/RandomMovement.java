package model.movement;

import model.Position;

import java.util.Random;
import java.util.function.Predicate;

public class RandomMovement implements MovementStrategy {
    private static final int MAX_TRIES = 11;
    private final Random random = new Random();

    @Override
    public Position move(Position current, Predicate<Position> walkable) {
        for (int i = 0; i < MAX_TRIES; i++) {
            Position next = new Position(current.getX() + random.nextInt(3) - 1,
                    current.getY() + random.nextInt(3) - 1);
            if (walkable.test(next)) return next;
        }
        return current;
    }
}