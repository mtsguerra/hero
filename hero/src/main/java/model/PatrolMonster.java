package model;

public class PatrolMonster extends Monster {
    // 1: right, -1: left
    private int directionX = 1;

    public PatrolMonster(int x, int y) {
        super(x, y);
    }

    @Override
    public Position move() {
        return new Position(getPosition().getX() + directionX, getPosition().getY());
    }

    public void reverseDirection() {
        this.directionX = -this.directionX;
    }
}