package model;

import java.awt.Color;

// One square cell.
public class Block {
    public static final int SIZE = 30;

    private int x, y;
    private final Color color;

    public Block(Color color) {
        this.color = color;
    }

    public Block(Color color, int x, int y) {
        this(color);
        setPosition(x, y);
    }

    public int   getX()     { return x; }
    public int   getY()     { return y; }
    public Color getColor() { return color; }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void translate(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }
}
