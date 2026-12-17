package model;

public class Armor extends Item {
    private static final int DEFENSE_BONUS = 3;

    /**
     * Generates an armor at a position.
     * @param x The x of the armor.
     * @param y The y of the armor.
     */
    public Armor(int x, int y) {
        super(x, y);
    }

    @Override
    public void applyTo(Hero hero) {
        hero.increaseDefense(DEFENSE_BONUS);
    }

    @Override public String getPickupMessage() {
        return "Armor: +" + DEFENSE_BONUS + " DEF";
    }
}