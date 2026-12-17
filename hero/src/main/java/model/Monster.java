package model;

import model.movement.MovementStrategy;

import java.util.function.Predicate;

public abstract class Monster extends Element {
    private static final int DEFAULT_HEALTH = 30;
    private static final int DEFAULT_DAMAGE = 10;

    private final MovementStrategy strategy;
    private int health;
    private final int damage;

    /**
     * Generates a monster with the default health and damage.
     * @param x The x of the monster.
     * @param y The y of the monster.
     * @param strategy The strategy that decides how the monster moves.
     */
    public Monster(int x, int y, MovementStrategy strategy) {
        this(x, y, strategy, DEFAULT_HEALTH, DEFAULT_DAMAGE);
    }

    /**
     * Generates a monster at a position.
     * @param x The x of the monster.
     * @param y The y of the monster.
     * @param strategy The strategy that decides how the monster moves.
     * @param health The starting health of the monster.
     * @param damage The damage the monster deals to the hero.
     */
    public Monster(int x, int y, MovementStrategy strategy, int health, int damage) {
        super(x, y);
        this.strategy = strategy;
        this.health = health;
        this.damage = damage;
    }


    /**
     * Gets the damage this monster deals to the hero.
     * @return The damage of the monster.
     */
    public int getDamage() {
        return damage;
    }

    /**
     * Gets the monster's remaining health.
     * @return The health of the monster.
     */
    public int getHealth() {
        return health;
    }

    /**
     * Decreases the monster's health, never below zero.
     * @param amount The damage received.
     */
    public void takeDamage(int amount) {
        health = Math.max(0, health - amount);
    }

    /**
     * Checks if the monster has no health left.
     * @return True if the monster is dead, false otherwise.
     */
    public boolean isDead() {
        return health <= 0;
    }

    /**
     * Moves the monster to the position chosen by its movement strategy.
     * @param walkable Tells whether a position can be occupied.
     */
    public void move(Predicate<Position> walkable) {
        setPosition(strategy.move(getPosition(), walkable));
    }
}