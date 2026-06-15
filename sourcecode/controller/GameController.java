package controller;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import model.Block;
import model.GameField;
import model.GameState;
import model.ScoreModel;
import model.mino.Mino;

// Owns the game state, routes input to the model, and exposes data to the view.
public class GameController {
    // Window size constants
    public static final int WINDOW_WIDTH  = 1280;
    public static final int WINDOW_HEIGHT = 720;

    private static final int FIELD_TOP_Y  = 50;
    private static final int FIELD_LEFT_X = (WINDOW_WIDTH / 2) - (GameField.WIDTH_PX / 2);

    private static final int NEXT_OFFSET_X = 175;
    private static final int NEXT_OFFSET_Y = 500;

    // Frames the red flash stays on after clearing a line.
    private static final int EFFECT_FRAMES = 10;

    private final GameField field;
    private final ScoreModel stats = new ScoreModel();
    private final List<Block> staticBlocks = new ArrayList<>();
    private final MinoFactory factory;
    private final KeyHandler input;

    // Spawn positions
    private final int minoStartX;
    private final int minoStartY;
    private final int nextMinoX;
    private final int nextMinoY;

    private GameState gameState = GameState.MENU;
    private GameState preHelp   = GameState.MENU;
    private boolean existCurrentPlaying = false;
    private Mino currentMino, nextMino;

    // Line-clear red flash state
    private boolean effectOn = false;
    private final List<Integer> effectY = new ArrayList<>();
    private int effectCounter = 0;

    public GameController(KeyHandler input) {
        this.input   = input;
        this.field   = new GameField(FIELD_LEFT_X, FIELD_TOP_Y);
        this.factory = new MinoFactory(field, staticBlocks);

        this.minoStartX = field.getLeftX() + (field.getWidth() / 2) - Block.SIZE;
        this.minoStartY = field.getTopY()  - Block.SIZE * 2;
        this.nextMinoX  = field.getRightX() + NEXT_OFFSET_X;
        this.nextMinoY  = field.getTopY()   + NEXT_OFFSET_Y;

        initNewGame();
    }

    // Getters for the view
    public GameField     getField()             { return field; }
    public ScoreModel    getStats()             { return stats; }
    public GameState     getGameState()         { return gameState; }
    public GameState     getPreHelp()           { return preHelp; }
    public boolean       existsCurrentPlaying() { return existCurrentPlaying; }
    public Mino          getCurrentMino()       { return currentMino; }
    public Mino          getNextMino()          { return nextMino; }
    // Defensive copy: the View iterates these on the EDT while the game thread
    // mutates the originals — returning unmodifiableList(...) only blocks writes
    // through the wrapper, it does NOT prevent ConcurrentModificationException.
    public List<Block>   getStaticBlocks()      { return new ArrayList<>(staticBlocks); }
    public boolean       isEffectOn()           { return effectOn; }
    public List<Integer> getEffectY()           { return new ArrayList<>(effectY); }

    public void initNewGame() {
        stats.reset();
        staticBlocks.clear();
        effectY.clear();
        effectOn = false;
        effectCounter = 0;

        currentMino = factory.pickMino();
        currentMino.setXY(minoStartX, minoStartY);
        nextMino = factory.pickMino();
        nextMino.setXY(nextMinoX, nextMinoY);
    }

    // Called by GameEngine every frame.
    public void update() {
        handleGlobalKeys();
        if (gameState == GameState.PLAYING) {
            updatePlay();
        }
        updateLineClearEffect();
    }

    // State keys: P, H, B, N, Q
    private void handleGlobalKeys() {
        if (input.consumePause()) {
            if (gameState == GameState.PLAYING) {
                gameState = GameState.PAUSED;
            } else if (gameState == GameState.PAUSED
                    || (gameState == GameState.MENU && existCurrentPlaying)) {
                gameState = GameState.PLAYING;
            }
        }

        if (input.consumeHelp()) {
            if (gameState == GameState.PAUSED) { preHelp = GameState.PAUSED; gameState = GameState.HELP; }
            if (gameState == GameState.MENU)   { preHelp = GameState.MENU;   gameState = GameState.HELP; }
        }

        if (input.consumeBack()) {
            if (gameState == GameState.PLAYING)  gameState = GameState.MENU;
            if (gameState == GameState.HELP)     gameState = preHelp;
            if (gameState == GameState.GAMEOVER) { existCurrentPlaying = false; gameState = GameState.MENU; }
        }

        if (input.consumeQuit()) {
            if (gameState == GameState.MENU) {
                int confirm = JOptionPane.showConfirmDialog(null,
                        "Are you sure to quit?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) System.exit(0);
            }
        }

        if (input.consumeNewGame()) {
            if (gameState == GameState.MENU || gameState == GameState.PAUSED || gameState == GameState.GAMEOVER) {
                initNewGame();
                existCurrentPlaying = true;
                gameState = GameState.PLAYING;
            }
        }
    }

    // Gameplay step while PLAYING.
    private void updatePlay() {
        if (!currentMino.isActive()) {
            // Lock the 4 blocks into the static list.
            for (Block blk : currentMino.getBlocks()) staticBlocks.add(blk);

            // Game Over if any locked block is above the field's top.
            for (Block blk : currentMino.getBlocks()) {
                if (blk.getY() < field.getTopY()) {
                    gameState = GameState.GAMEOVER;
                    return;
                }
            }

            checkDelete();

            currentMino = nextMino;
            currentMino.setXY(minoStartX, minoStartY);
            nextMino = factory.pickMino();
            nextMino.setXY(nextMinoX, nextMinoY);
            return;
        }

        if (input.consumeUp())    currentMino.rotate();
        if (input.consumeLeft())  currentMino.moveLeft();
        if (input.consumeDown())  currentMino.softDrop();
        if (input.consumeRight()) currentMino.moveRight();
        if (input.consumeHardDrop()) {
            currentMino.hardDrop();
            return; // skip tick this frame, piece is already inactive
        }

        currentMino.tick(stats.getDropInterval());
    }

    private void updateLineClearEffect() {
        if (!effectOn) return;
        effectCounter++;
        if (effectCounter >= EFFECT_FRAMES) {
            effectOn = false;
            effectCounter = 0;
            effectY.clear();
        }
    }

    // Clear full rows and shift everything above down by one cell.
    private void checkDelete() {
        int linesCleared = 0;

        for (int y = field.getTopY(); y < field.getBottomY(); y += Block.SIZE) {
            int blockCount = 0;
            for (Block s : staticBlocks) {
                if (s.getY() == y) blockCount++;
            }

            if (blockCount == GameField.BLOCKS_WIDE) {
                effectOn = true;
                effectY.add(y);

                final int rowY = y;
                staticBlocks.removeIf(blk -> blk.getY() == rowY);

                stats.addLines(1);
                linesCleared++;

                // Every 10 lines: level up and speed up.
                if (stats.getLines() % 10 == 0 && stats.getDropInterval() > 1) {
                    stats.levelUp();
                    if (stats.getDropInterval() > 10) stats.decreaseDropInterval(10);
                    else                              stats.decreaseDropInterval(1);
                }

                // Shift blocks above the cleared row down by one cell.
                for (Block s : staticBlocks) {
                    if (s.getY() < y) s.translate(0, Block.SIZE);
                }
            }
        }

        stats.addScoreForLines(linesCleared);
    }
}
