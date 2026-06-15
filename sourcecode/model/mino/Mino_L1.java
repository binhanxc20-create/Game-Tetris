package model.mino;

import java.awt.Color;
import model.Block;

public class Mino_L1 extends Mino {
    public Mino_L1() {
        create(Color.orange);
    }

    @Override
    public void getDirection1() {
        int x = b[0].getX();
        int y = b[0].getY();
        tempB[0].setPosition(x,              y);
        tempB[1].setPosition(x,              y - Block.SIZE);
        tempB[2].setPosition(x,              y + Block.SIZE);
        tempB[3].setPosition(x + Block.SIZE, y + Block.SIZE);
        updateXY(1);
    }

    @Override
    public void getDirection2() {
        int x = b[0].getX();
        int y = b[0].getY();
        tempB[0].setPosition(x,              y);
        tempB[1].setPosition(x + Block.SIZE, y);
        tempB[2].setPosition(x - Block.SIZE, y);
        tempB[3].setPosition(x - Block.SIZE, y + Block.SIZE);
        updateXY(2);
    }

    @Override
    public void getDirection3() {
        int x = b[0].getX();
        int y = b[0].getY();
        tempB[0].setPosition(x,              y);
        tempB[1].setPosition(x,              y + Block.SIZE);
        tempB[2].setPosition(x,              y - Block.SIZE);
        tempB[3].setPosition(x - Block.SIZE, y - Block.SIZE);
        updateXY(3);
    }

    @Override
    public void getDirection4() {
        int x = b[0].getX();
        int y = b[0].getY();
        tempB[0].setPosition(x,              y);
        tempB[1].setPosition(x - Block.SIZE, y);
        tempB[2].setPosition(x + Block.SIZE, y);
        tempB[3].setPosition(x + Block.SIZE, y - Block.SIZE);
        updateXY(4);
    }

    @Override
    public void setXY(int x, int y) {
        b[0].setPosition(x,              y);
        b[1].setPosition(x,              y - Block.SIZE);
        b[2].setPosition(x,              y + Block.SIZE);
        b[3].setPosition(x + Block.SIZE, y + Block.SIZE);
    }
}
