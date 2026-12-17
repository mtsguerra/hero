package model;

public class Weapon extends Item {
    private static final int ATTACK_BONUS = 5;

    /**
     * Generates a weapon at a position.
     * @param x The x of the weapon.
     * @param y The y of the weapon.
     */
    public Weapon(int x, int y) {
        super(x, y);
    }

    @Override
    public void applyTo(Hero hero) {
        hero.increaseAttackPower(ATTACK_BONUS);
    }

    @Override public String getPickupMessage() {
        return "Weapon: +" + ATTACK_BONUS + " ATK";
    }
}