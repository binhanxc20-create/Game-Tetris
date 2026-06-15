package model.mino;

import java.awt.Color;
import model.Block;

public class Mino_Bar extends Mino {
    public Mino_Bar() {
        create(Color.cyan);
    }

    @Override
    public void getDirection1() {
        int x = b[0].getX();
        int y = b[0].getY();
        tempB[0].setPosition(x,                  y);
        tempB[1].setPosition(x - Block.SIZE,     y);
        tempB[2].setPosition(x + Block.SIZE,     y);
        tempB[3].setPosition(x + Block.SIZE * 2, y);
        updateXY(1);
    }

    @Override
    public void getDirection2() {
        int x = b[0].getX();
        int y = b[0].getY();
        tempB[0].setPosition(x, y);
        tempB[1].setPosition(x, y - Block.SIZE);
        tempB[2].setPosition(x, y + Block.SIZE);
        tempB[3].setPosition(x, y + Block.SIZE * 2);
        updateXY(2);
    }

    // Bar has only 2 shapes (horizontal / vertical), reuse them.
    @Override public void getDirection3() { getDirection1(); }
    @Override public void getDirection4() { getDirection2(); }

    @Override
    public void setXY(int x, int y) {
        b[0].setPosition(x,                  y);
        b[1].setPosition(x - Block.SIZE,     y);
        b[2].setPosition(x + Block.SIZE,     y);
        b[3].setPosition(x + Block.SIZE * 2, y);
    }
}
