package model.movement;

import model.Position;

import java.util.function.Predicate;

public class PatrolMovement implements MovementStrategy {
    // 1: right, -1: left
    private int directionX = 1;

    @Override
    public Position move(Position current, Predicate<Position> walkable) {
        Position next = new Position(current.getX() + directionX, current.getY());
        if (walkable.test(next)) return next;

        // wall hit: invert direction and take a step back
        directionX = -directionX;
        Position bounce = new Position(current.getX() + directionX, current.getY());
        return walkable.test(bounce) ? bounce : current;
    }
}