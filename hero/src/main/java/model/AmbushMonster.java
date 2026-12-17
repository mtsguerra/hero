package model;

import model.movement.AmbushMovement;

public class AmbushMonster extends Monster {
    private static final int HEALTH = 30;
    private static final int DAMAGE = 15;

    private final AmbushMovement movement;

    /**
     * Generates an ambush monster at a position.
     * @param x The x of the monster.
     * @param y The y of the monster.
     * @param hero The hero it will chase once it sees them.
     */
    public AmbushMonster(int x, int y, Hero hero) {
        this(x, y, new AmbushMovement(hero));
    }

    private AmbushMonster(int x, int y, AmbushMovement movement) {
        super(x, y, movement, HEALTH, DAMAGE);
        this.movement = movement;
    }

    /**
     * Checks if the monster has revealed itself to the hero.
     * @return True if it is already chasing the hero, false otherwise.
     */
    public boolean isRevealed() {
        return movement.isRevealed();
    }
}