package controller;

import gui.GUI;
import model.Coin;
import model.Position;
import model.arena.Arena;

public class HeroController {
    private final Arena arena;

    public HeroController(Arena arena) {
        this.arena = arena;
    }

    /**
     * Moves the hero.
     * Retrieves coins at the new position and checks if it reached the door
     * (when opened).
     * @param action The action to process.
     * @return True if the hero moved, false otherwise.
     */
    public boolean processAction(GUI.ACTION action) {
        Position position = switch (action) {
            case UP -> arena.getHero().moveUp();
            case DOWN -> arena.getHero().moveDown();
            case LEFT -> arena.getHero().moveLeft();
            case RIGHT -> arena.getHero().moveRight();
            default -> null;
        };
        if (position == null || !arena.canMoveElement(position)) return false;

        arena.getHero().setPosition(position);
        retrieveCoins();
        verifyDoorCollision();
        return true;
    }

    /**
     * Removes a coin from the arena if it is at the same position as the hero.
     */
    private void retrieveCoins() {
        for (Coin coin : arena.getCoins()) {
            if (coin.getPosition().equals(arena.getHero().getPosition())) {
                arena.collectCoin(coin);
                break; // no other coin will be at the same position
            }
        }
        if (arena.getCoinsCollected() >= 5 && arena.getDoor() != null) {
            arena.getDoor().setOpen(true);
        }
    }

    private void verifyDoorCollision() {
        if (arena.getDoor() != null && arena.getDoor().isOpen() &&
                arena.getDoor().getPosition().equals(arena.getHero().getPosition())) {
            arena.setLevelCompleted(true);
        }
    }
}