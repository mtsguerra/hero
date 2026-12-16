package controller;

import model.Monster;
import model.PatrolMonster;
import model.Position;
import model.arena.Arena;

public class MonsterController {
    private final Arena arena;

    public MonsterController(Arena arena) {
        this.arena = arena;
    }

    /**
     * Moves the monsters.
     * Handles deterministic bouncing for patrol monsters and random attempts
     * for others.
     */
    public void moveMonsters() {
        for (Monster monster : arena.getMonsters()) {
            if (monster instanceof PatrolMonster patrolMonster) {
                Position next = patrolMonster.move();
                if (arena.canMoveElement(next)) {
                    patrolMonster.setPosition(next);
                } else {
                    // wall hit: invert direction and take a step back
                    patrolMonster.reverseDirection();
                    Position bounce = patrolMonster.move();
                    if (arena.canMoveElement(bounce)) {
                        patrolMonster.setPosition(bounce);
                    }
                }
            } else {
                int tries = 0;
                while (tries++ < 11) {
                    Position newPosition = monster.move();
                    if (arena.canMoveElement(newPosition)) {
                        monster.setPosition(newPosition);
                        break;
                    }
                }
            }
        }
    }

    /**
     * Verifies if the hero collides with any monsters in the arena.
     * Iterates through the list of monsters to check if any monster's position matches
     * the hero's current position. If a match is found, the hero's health is decreased
     * by 10, and the monster is moved to an adjacent position not occupied by a wall.
     */
    public void checkCollisions() {
        for (Monster monster : arena.getMonsters()) {
            if (monster.getPosition().equals(arena.getHero().getPosition())) {
                arena.getHero().decreaseHealth(10);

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