package model;

public abstract class Item extends Element {
    /**
     * Generates an item at a position.
     * @param x The x of the item.
     * @param y The y of the item.
     */
    public Item(int x, int y) {
        super(x, y);
    }

    /**
     * Applies the effect of the item to the hero.
     * @param hero The hero.
     */
    public abstract void applyTo(Hero hero);

    /**
     * Describes the effect of the item, to show when it is picked up.
     * @return The pickup message.
     */
    public abstract String getPickupMessage();
}