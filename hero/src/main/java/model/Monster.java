package model;

import model.movement.MovementStrategy;

import java.util.function.Predicate;

public abstract class Monster extends Element {
    private final MovementStrategy strategy;

    /**
     * Initializes a monster at the specified position.
     * @param x The x-coordinate of the monster.
     * @param y The y-coordinate of the monster.
     * @param strategy The strategy that decides how the monster moves.
     */
    public Monster(int x, int y, MovementStrategy strategy) {
        super(x, y);
        this.strategy = strategy;
    }

    /**
     * Moves the monster to the position chosen by its movement strategy.
     * @param walkable Tells whether a position can be occupied.
     */
    public void move(Predicate<Position> walkable) {
        setPosition(strategy.move(getPosition(), walkable));
    }
}