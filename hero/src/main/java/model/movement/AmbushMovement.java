package model.movement;

import model.Hero;
import model.Position;

import java.util.function.Predicate;

public class AmbushMovement implements MovementStrategy {
    private static final int SIGHT_RADIUS = 5;

    private final Hero hero;
    private final MovementStrategy patrol = new PatrolMovement();
    // stays inactive until the hero is seen
    private MovementStrategy tracking;

    /**
     * Generates an ambush movement that patrols until it sees the hero.
     * @param hero The hero to look for and then chase.
     */
    public AmbushMovement(Hero hero) {
        this.hero = hero;
    }

    /**
     * Checks if the movement has already seen the hero and switched to tracking.
     * @return True if the hero was seen, false otherwise.
     */
    public boolean isRevealed() {
        return tracking != null;
    }

    @Override
    public Position move(Position current, Predicate<Position> walkable) {
        if (!isRevealed() && distanceToHero(current) <= SIGHT_RADIUS) {
            tracking = new TrackingMovement(hero);
        }
        return isRevealed() ? tracking.move(current, walkable) : patrol.move(current, walkable);
    }

    private int distanceToHero(Position current) {
        Position target = hero.getPosition();
        return Math.abs(current.getX() - target.getX()) + Math.abs(current.getY() - target.getY());
    }
}