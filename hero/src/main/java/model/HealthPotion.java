package model;

public class HealthPotion extends Item {
    private static final int HEAL_AMOUNT = 30;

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
        hero.heal(HEAL_AMOUNT);
    }

    @Override public String getPickupMessage() {
        return "Potion: +" + HEAL_AMOUNT + " HP";
    }
}