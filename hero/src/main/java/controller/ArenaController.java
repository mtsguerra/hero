package controller;

import gui.GUI;
import model.arena.Arena;

public class ArenaController {
    private final Arena arena;
    private final HeroController heroController;
    private final MonsterController monsterController;

    public ArenaController(Arena arena) {
        this.arena = arena;
        this.heroController = new HeroController(arena);
        this.monsterController = new MonsterController(arena);
    }

    /**
     * Advances the game by one turn.
     * If the hero moved, moves the monsters and verifies if the hero collides
     * with any monster. The monsters only act when the hero actually moves.
     * @param action The action chosen by the player.
     */
    public void step(GUI.ACTION action) {
        if (heroController.processAction(action)) {
            arena.incrementTurns();
            monsterController.moveMonsters();
            monsterController.checkCollisions();
        }
    }
}