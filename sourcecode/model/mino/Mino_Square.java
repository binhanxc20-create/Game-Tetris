package model.mino;

import java.awt.Color;
import model.Block;

public class Mino_Square extends Mino {
    public Mino_Square() {
        create(Color.yellow);
    }

    // Square does not rotate. Methods kept empty to satisfy the abstract contract.
    @Override public void getDirection1() {}
    @Override public void getDirection2() {}
    @Override public void getDirection3() {}
    @Override public void getDirection4() {}

    @Override
    public void setXY(int x, int y) {
        b[0].setPosition(x,              y);
        b[1].setPosition(x,              y + Block.SIZE);
        b[2].setPosition(x + Block.SIZE, y);
        b[3].setPosition(x + Block.SIZE, y + Block.SIZE);
    }
}
