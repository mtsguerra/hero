package model;

public class Hero extends Element {

    private static final int MAX_HEALTH = 100;
    private int speed = 1;
    private int defense = 0;
    private int health = 100;
    private int attackPower = 10;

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

    /**
     * Receives a hit from a monster, reduced by the hero's defense.
     * A hit always deals at least 1 damage.
     * @param damage The damage of the attack before the defense.
     */
    public void receiveHit(int damage) {
        decreaseHealth(Math.max(1, damage - defense));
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
}