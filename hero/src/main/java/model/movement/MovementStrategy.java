package model.movement;

import model.Position;

import java.util.function.Predicate;

public interface MovementStrategy {
    /**
     * Chooses the next position of a monster.
     * @param current The current position of the monster.
     * @param walkable Tells whether a position can be occupied.
     * @return The position to move to, or the current one if the monster cannot move.
     */
    Position move(Position current, Predicate<Position> walkable);
}