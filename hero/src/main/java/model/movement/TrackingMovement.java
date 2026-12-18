package model.movement;

import model.Hero;
import model.Position;

import java.util.function.Predicate;

public class TrackingMovement implements MovementStrategy {
    private static final int TRACKING_INTERVAL = 7;

    private final Hero hero;
    private final MovementStrategy wander = new RandomMovement();
    private int stepCounter = 0;
    private Position lastKnownTarget;

    public TrackingMovement(Hero hero) {
        this.hero = hero;
        this.lastKnownTarget = hero.getPosition();
    }

    @Override
    public Position move(Position current, Predicate<Position> walkable) {
        stepCounter++;

        // updates the target every TRACKING_INTERVAL turns
        if (stepCounter % TRACKING_INTERVAL == 0) {
            lastKnownTarget = hero.getPosition();
        }

        // at the last known spot: wander randomly
        if (current.equals(lastKnownTarget)) {
            return wander.move(current, walkable);
        }

        // focusing on the dominant axis
        int diffX = lastKnownTarget.getX() - current.getX();
        int diffY = lastKnownTarget.getY() - current.getY();
        int stepX = 0;
        int stepY = 0;
        if (Math.abs(diffX) >= Math.abs(diffY)) {
            stepX = Integer.compare(diffX, 0);
        } else {
            stepY = Integer.compare(diffY, 0);
        }

        Position next = new Position(current.getX() + stepX, current.getY() + stepY);
        if (walkable.test(next)) return next;

        // blocked on the main axis: try the other one, then wander
        Position other = stepX != 0
                ? new Position(current.getX(), current.getY() + Integer.compare(diffY, 0))
                : new Position(current.getX() + Integer.compare(diffX, 0), current.getY());
        if (!other.equals(current) && walkable.test(other)) return other;
        return wander.move(current, walkable);
    }
}