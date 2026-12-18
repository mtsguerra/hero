package controller;

import model.Monster;
import model.Position;
import model.arena.Arena;

public class MonsterController {
    private final Arena arena;

    public MonsterController(Arena arena) {
        this.arena = arena;
    }

    /**
     * Moves the monsters.
     * Each monster decides its next position with its own movement strategy.
     */
    public void moveMonsters() {
        for (Monster monster : arena.getMonsters()) {
            monster.move(arena::canMoveElement);
        }
    }

    /**
     * Verifies if the hero collides with any monsters in the arena.
     * Iterates through the list of monsters to check if any monster's position matches
     * the hero's current position. If a match is found, the hero's health is decreased
     * by the monster's damage, and the monster is moved to an adjacent
     * position not occupied by a wall.
     */
    public void checkCollisions() {
        for (Monster monster : arena.getMonsters()) {
            if (monster.getPosition().equals(arena.getHero().getPosition())) {
                int damage = monster.getDamage() * arena.getDifficulty().getDamagePercent() / 100;
                int taken = arena.getHero().receiveHit(damage);                arena.addMessage("It hits you -" + taken);

                Position[] adjacentPositions = new Position[]{
                        new Position(monster.getPosition().getX() + 1, monster.getPosition().getY()),
                        new Position(monster.getPosition().getX() - 1, monster.getPosition().getY()),
                        new Position(monster.getPosition().getX(), monster.getPosition().getY() + 1),
                        new Position(monster.getPosition().getX(), monster.getPosition().getY() - 1)
                };

                for (Position adj : adjacentPositions) {
                    if (arena.canMoveElement(adj) && !adj.equals(arena.getHero().getPosition())) {
                        monster.setPosition(adj);
                        break;
                    }
                }
                return;
            }
        }
    }
}