package controller;

import java.util.List;
import java.util.Random;

import model.Block;
import model.GameField;
import model.mino.*;

// Factory Method: random Mino + inject field reference into it.
public class MinoFactory {
    private final GameField field;
    private final List<Block> staticBlocks;
    private final Random random = new Random();

    public MinoFactory(GameField field, List<Block> staticBlocks) {
        this.field = field;
        this.staticBlocks = staticBlocks;
    }

    public Mino pickMino() {
        int i = random.nextInt(7);
        Mino mino;
        switch (i) {
            case 0:  mino = new Mino_L1();     break;
            case 1:  mino = new Mino_L2();     break;
            case 2:  mino = new Mino_Square(); break;
            case 3:  mino = new Mino_Bar();    break;
            case 4:  mino = new Mino_T();      break;
            case 5:  mino = new Mino_Z1();     break;
            default: mino = new Mino_Z2();     break; // case 6
        }
        mino.bindField(field, staticBlocks);
        return mino;
    }
}
