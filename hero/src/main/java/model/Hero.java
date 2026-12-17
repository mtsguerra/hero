package model;

public class Hero extends Element {

    private static final int MAX_HEALTH = 100;
    public static final int POTION_HEAL = 30;
    private int potions = 0;
    private int speed = 1;
    private int defense = 0;
    private int health = 100;
    private int attackPower = 10;
    private boolean hasKey = false;

    /**
     * Generates the hero at a position.
     * @param x The x of the hero.
     * @param y The y of the hero.
     */
    public Hero(int x, int y){
        super(x,y);
    }

    public Position moveUp() {
        return new Position(position.getX(), position.getY() - speed);
    }

    public Position moveDown() {
        return new Position(position.getX(), position.getY() + speed);
    }

    public Position moveLeft() {
        return new Position(position.getX() - speed, position.getY());
    }

    public Position  moveRight() {
        return new Position(position.getX() + speed, position.getY());
    }

    public int getHealth(){
        return health;
    }

    public void decreaseHealth(int damage){
        this.health = Math.max(0, this.health - damage);
    }

    public boolean isDead(){
        return health <= 0;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public boolean hasKey() {
        return hasKey;
    }

    public void giveKey() {
        hasKey = true;
    }

    public int getPotions() {
        return potions;
    }

    public void addPotion() {
        potions++;
    }

    public boolean isHealthFull() {
        return health == MAX_HEALTH;
    }

    /**
     * Drinks a stored potion, healing the hero if there is one.
     */
    public void usePotion() {
        potions--;
        heal(POTION_HEAL);
    }

    /**
     * Increases the hero's attack power.
     * @param amount The attack power to add.
     */
    public void increaseAttackPower(int amount) {
        attackPower += amount;
    }

    /**
     * Increases the hero's defense.
     * @param amount The defense to add.
     */
    public void increaseDefense(int amount) {
        defense += amount;
    }

    public int getDefense() {
        return defense;
    }

    /**
     * Receives a hit from a monster, reduced by the hero's defense.
     * A hit always deals at least 1 damage.
     * @param damage The damage of the attack before the defense.
     * @return The damage the hero actually took.
     */
    public int receiveHit(int damage) {
        int taken = Math.max(1, damage - defense);
        decreaseHealth(taken);
        return taken;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Increases the hero's health, never above the maximum.
     * @param amount The health to recover.
     */
    public void heal(int amount) {
        health = Math.min(MAX_HEALTH, health + amount);
    }

    /**
     * Copies health, attack power and defense from another hero,
     * used to carry the stats over to the next level.
     * @param other The hero to copy from.
     */
    public void copyStatsFrom(Hero other) {
        health = other.health;
        attackPower = other.attackPower;
        defense = other.defense;
        potions = other.potions;
    }
}