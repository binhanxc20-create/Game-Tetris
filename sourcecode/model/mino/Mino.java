package model.mino;

import java.awt.Color;
import java.util.List;

import model.Block;
import model.GameField;

// Base class for all tetrominoes.
// Controller calls moveLeft/moveRight/softDrop/rotate/hardDrop/tick.
// Field and static blocks are injected via bindField so Mino has no
// dependency on GameController or KeyHandler.
public abstract class Mino {
    // 4 blocks that form the shape
    protected final Block[] b     = new Block[4];
    // tempB is a scratch buffer used to validate a rotation before committing
    protected final Block[] tempB = new Block[4];

    private boolean active = true;
    private int direction = 1;
    private int autoDropCounter   = 0;
    private int deactivateCounter = 0;

    // Frames to wait after touching ground before locking the piece.
    private static final int DEACTIVATE_DELAY = 45;

    protected GameField field;
    protected List<Block> staticBlocks;

    private boolean leftCollision, rightCollision, bottomCollision;

    // Each subclass defines its 4 rotation states
    public abstract void getDirection1();
    public abstract void getDirection2();
    public abstract void getDirection3();
    public abstract void getDirection4();

    // Abstract so each subclass MUST place its 4 blocks from origin (x, y).
    public abstract void setXY(int x, int y);

    public void bindField(GameField field, List<Block> staticBlocks) {
        this.field = field;
        this.staticBlocks = staticBlocks;
    }

    public Block[] getBlocks() { return b; }
    public boolean isActive()  { return active; }

    protected void create(Color c) {
        for (int i = 0; i < 4; i++) {
            b[i]     = new Block(c);
            tempB[i] = new Block(c);
        }
    }

    // Collision against walls and static blocks, for a move. 
    private void checkMovementCollision() {
        leftCollision = rightCollision = bottomCollision = false;
        checkStaticBlockCollision_Movement();

        for (Block blk : b) {
            if (blk.getX() == field.getLeftX())                leftCollision   = true;
            if (blk.getX() + Block.SIZE == field.getRightX())  rightCollision  = true;
            if (blk.getY() + Block.SIZE == field.getBottomY()) bottomCollision = true;
        }
    }

    // Collision check on tempB (used before committing a rotation).
    private void checkRotationCollision() {
        leftCollision = rightCollision = bottomCollision = false;
        checkStaticBlockCollision_Rotation();

        for (Block blk : tempB) {
            if (blk.getX() < field.getLeftX())                leftCollision   = true;
            if (blk.getX() + Block.SIZE > field.getRightX())  rightCollision  = true;
            if (blk.getY() + Block.SIZE > field.getBottomY()) bottomCollision = true;
        }
    }

    private void checkStaticBlockCollision_Movement() {
        for (Block s : staticBlocks) {
            int sx = s.getX();
            int sy = s.getY();
            for (Block blk : b) {
                if (blk.getY() + Block.SIZE == sy && blk.getX() == sx) bottomCollision = true;
                if (blk.getX() - Block.SIZE == sx && blk.getY() == sy) leftCollision   = true;
                if (blk.getX() + Block.SIZE == sx && blk.getY() == sy) rightCollision  = true;
            }
        }
    }

    private void checkStaticBlockCollision_Rotation() {
        // If rotated position overlaps a static block, block the rotation.
        for (Block s : staticBlocks) {
            int sx = s.getX();
            int sy = s.getY();
            for (Block blk : tempB) {
                if (blk.getX() == sx && blk.getY() == sy) leftCollision = true;
            }
        }
    }

    // Subclasses fill tempB then call this to commit when there is no collision.
    protected void updateXY(int direction) {
        checkRotationCollision();
        if (!leftCollision && !rightCollision && !bottomCollision) {
            this.direction = direction;
            for (int i = 0; i < 4; i++) {
                b[i].setPosition(tempB[i].getX(), tempB[i].getY());
            }
        }
    }

    // ----- API called by GameController -----

    public void rotate() {
        switch (direction) {
            case 1: getDirection2(); break;
            case 2: getDirection3(); break;
            case 3: getDirection4(); break;
            case 4: getDirection1(); break;
        }
    }

    public void moveLeft() {
        checkMovementCollision();
        if (!leftCollision) translateAll(-Block.SIZE, 0);
    }

    public void moveRight() {
        checkMovementCollision();
        if (!rightCollision) translateAll(Block.SIZE, 0);
    }

    public void softDrop() {
        checkMovementCollision();
        if (!bottomCollision) {
            translateAll(0, Block.SIZE);
            autoDropCounter = 0;
        }
    }

    public void hardDrop() {
        while (true) {
            checkMovementCollision();
            if (bottomCollision) break;
            translateAll(0, Block.SIZE);
        }
        active = false;
    }

    // Per-frame tick: auto-drop, or count down until lock when on ground.
    public void tick(int dropInterval) {
        checkMovementCollision();
        if (bottomCollision) {
            deactivateCounter++;
            if (deactivateCounter == DEACTIVATE_DELAY) active = false;
        } else {
            deactivateCounter = 0;
            autoDropCounter++;
            if (autoDropCounter >= dropInterval) {
                translateAll(0, Block.SIZE);
                autoDropCounter = 0;
            }
        }
    }

    private void translateAll(int dx, int dy) {
        for (Block blk : b) blk.translate(dx, dy);
    }
}
