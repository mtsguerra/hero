package model;

public class HealthPotion extends Item {

    /**
     * Generates a health potion at a position.
     * @param x The x of the potion.
     * @param y The y of the potion.
     */
    public HealthPotion(int x, int y) {
        super(x, y);
    }

    @Override
    public void applyTo(Hero hero) {
        hero.addPotion();
    }

    @Override public String getPickupMessage() {
        return "Potion stored (H to drink)";
    }
}