package model;

public abstract class Monster extends Element {

    public Monster(int x, int y) {
        super(x,y);
    }

    public abstract Position move();
}