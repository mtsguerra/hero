package model;

public class Key extends Item {
    /**
     * Generates a key at a position.
     * @param x The x of the key.
     * @param y The y of the key.
     */
    public Key(int x, int y) {
        super(x, y);
    }

    @Override
    public void applyTo(Hero hero) {
        hero.giveKey();
    }

    @Override
    public String getPickupMessage() {
        return "Key found! Reach the stairs";
    }
}