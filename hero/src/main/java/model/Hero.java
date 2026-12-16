package model;

public class Hero extends Element {

    private int speed = 1;
    private int health = 100;
    private int attackPower = 10;
    private static final int MAX_HEALTH = 100;

    /**
     * Initializes a hero at the specified position.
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