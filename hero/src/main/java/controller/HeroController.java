package controller;

import gui.GUI;
import model.Coin;
import model.Position;
import model.arena.Arena;
import model.Monster;
import model.Item;
import model.Hero;

public class HeroController {
    private final Arena arena;

    public HeroController(Arena arena) {
        this.arena = arena;
    }

    /**
     * Moves the hero or, if there is a monster in the target position, attacks it.
     * After moving, retrieves coins and items at the new position and checks if
     * it reached the stairs.
     * @param action The action to process.
     * @return True if the hero moved or attacked, false otherwise.
     */
    public boolean processAction(GUI.ACTION action) {
        if (action == GUI.ACTION.HEAL) {
            startTurn();
            return drinkPotion();
        }
        Position position = switch (action) {
            case UP -> arena.getHero().moveUp();
            case DOWN -> arena.getHero().moveDown();
            case LEFT -> arena.getHero().moveLeft();
            case RIGHT -> arena.getHero().moveRight();
            default -> null;
        };
        if (position == null) return false;
        startTurn();

        Monster target = arena.getMonsterAt(position);
        if (target != null) {
            attack(target);
            return true;   // the turn is spent attacking, the hero stays in place
        }

        if (!arena.canMoveElement(position)) return false;
        arena.getHero().setPosition(position);
        retrieveCoins();
        pickUpItem();
        verifyStairsCollision();
        return true;
    }

    /**
     * Starts a new turn: forgets the messages and the hit of the previous one.
     */
    private void startTurn() {
        arena.clearMessages();
        arena.getHero().clearHit();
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
    }

    /**
     * Applies the effect of the item at the hero's position and removes it from the arena.
     */
    private void pickUpItem() {
        for (Item item : arena.getItems()) {
            if (item.getPosition().equals(arena.getHero().getPosition())) {
                item.applyTo(arena.getHero());
                arena.addMessage(item.getPickupMessage());
                arena.removeItem(item);
                break; // no other item will be at the same position
            }
        }
    }

    /**
     * Drinks a stored potion. Nothing happens, and no turn is spent, if the
     * hero has no potions or is already at full health.
     * @return True if a potion was drunk, false otherwise.
     */
    private boolean drinkPotion() {
        Hero hero = arena.getHero();
        if (hero.getPotions() == 0) {
            arena.addMessage("No potions");
            return false;
        }
        if (hero.isHealthFull()) {
            arena.addMessage("Health is full");
            return false;
        }
        hero.usePotion();
        arena.addMessage("Potion: +" + Hero.POTION_HEAL + " HP");
        return true;
    }

    /**
     * Attacks a monster, removing it from the arena if it dies.
     * @param monster The monster being attacked.
     */
    private void attack(Monster monster) {
        monster.takeDamage(arena.getHero().getAttackPower());
        if (monster.isDead()) {
            arena.killMonster(monster);
            arena.addMessage("You killed it!");
        } else {
            arena.addMessage("You hit it (" + monster.getHealth() + " left)");
        }
    }

    private void verifyStairsCollision() {
        if (arena.getStairs() != null &&
                arena.getStairs().getPosition().equals(arena.getHero().getPosition())) {
            if (arena.getHero().hasKey()) {
                arena.setLevelCompleted(true);
            } else {
                arena.addMessage("Locked! Find the key");
            }
        }
    }
}