package controller;

import gui.GUI;
import model.Coin;
import model.Position;
import model.arena.Arena;
import model.Monster;
import model.Item;

public class HeroController {
    private final Arena arena;

    public HeroController(Arena arena) {
        this.arena = arena;
    }

    /**
     * Moves the hero or, if there is a monster in the target position, attacks it.
     * After moving, retrieves coins and items at the new position and checks if
     * it reached the door (when opened).
     * @param action The action to process.
     * @return True if the hero moved or attacked, false otherwise.
     */
    public boolean processAction(GUI.ACTION action) {
        Position position = switch (action) {
            case UP -> arena.getHero().moveUp();
            case DOWN -> arena.getHero().moveDown();
            case LEFT -> arena.getHero().moveLeft();
            case RIGHT -> arena.getHero().moveRight();
            default -> null;
        };
        if (position == null) return false;

        Monster target = arena.getMonsterAt(position);
        if (target != null) {
            attack(target);
            return true;   // the turn is spent attacking, the hero stays in place
        }

        if (!arena.canMoveElement(position)) return false;
        arena.getHero().setPosition(position);
        retrieveCoins();
        pickUpItem();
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

    /**
     * Applies the effect of the item at the hero's position and removes it from the arena.
     */
    private void pickUpItem() {
        for (Item item : arena.getItems()) {
            if (item.getPosition().equals(arena.getHero().getPosition())) {
                item.applyTo(arena.getHero());
                arena.removeItem(item);
                break; // no other item will be at the same position
            }
        }
    }

    /**
     * Attacks a monster, removing it from the arena if it dies.
     * @param monster The monster being attacked.
     */
    private void attack(Monster monster) {
        monster.takeDamage(arena.getHero().getAttackPower());
        if (monster.isDead()) arena.killMonster(monster);
    }

    private void verifyDoorCollision() {
        if (arena.getDoor() != null && arena.getDoor().isOpen() &&
                arena.getDoor().getPosition().equals(arena.getHero().getPosition())) {
            arena.setLevelCompleted(true);
        }
    }
}