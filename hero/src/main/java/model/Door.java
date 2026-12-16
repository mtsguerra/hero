package model;

public class Door extends Element {
    private boolean open = false;

    public Door(int x, int y) {
        super(x, y);
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }
}