package model;

// Immutable playfield geometry. Decouples Mino from GameController.
public class GameField {
    public static final int BLOCKS_WIDE = 12;
    public static final int BLOCKS_TALL = 20;

    public static final int WIDTH_PX  = BLOCKS_WIDE * Block.SIZE; // 360
    public static final int HEIGHT_PX = BLOCKS_TALL * Block.SIZE; // 600

    private final int leftX;
    private final int topY;

    public GameField(int leftX, int topY) {
        this.leftX = leftX;
        this.topY  = topY;
    }

    public int getLeftX()   { return leftX; }
    public int getTopY()    { return topY; }
    public int getRightX()  { return leftX + WIDTH_PX; }
    public int getBottomY() { return topY + HEIGHT_PX; }
    public int getWidth()   { return WIDTH_PX; }
    public int getHeight()  { return HEIGHT_PX; }
}
