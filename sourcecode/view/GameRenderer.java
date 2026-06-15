package view;

import java.awt.*;
import controller.GameController;
import model.Block;
import model.GameField;
import model.GameState;

// Draws every screen. Reads from Controller via getters, never mutates state.
public class GameRenderer {
    private final GameController gc;

    public GameRenderer(GameController gc) {
        this.gc = gc;
    }

    public void draw(Graphics2D g2) {
        GameState state = gc.getGameState();

        if (state != GameState.MENU) {
            drawPlayScreen(g2);
        }

        if (state == GameState.MENU || state == GameState.PAUSED) {
            drawOverlayMenu(g2);
        } else if (state == GameState.HELP) {
            drawHelpScreen(g2);
        } else if (state == GameState.GAMEOVER) {
            drawGameOverScreen(g2);
        }
    }

    // ----- Play screen -----
    private void drawPlayScreen(Graphics2D g2) {
        GameField f = gc.getField();

        // Field border
        g2.setColor(Color.white);
        g2.setStroke(new BasicStroke(4f));
        g2.drawRect(f.getLeftX() - 4, f.getTopY() - 4, f.getWidth() + 8, f.getHeight() + 8);

        // NEXT box
        int x = f.getRightX() + 100;
        int y = f.getBottomY() - 200;
        g2.drawRect(x, y, 200, 200);
        g2.setFont(new Font("Arial", Font.PLAIN, 30));
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.drawString("NEXT", x + 60, y + 60);

        // Score box
        g2.drawRect(x, f.getTopY(), 250, 300);
        x += 40;
        y = f.getTopY() + 90;
        g2.drawString("LEVEL: " + gc.getStats().getLevel(),  x, y);
        y += 70;
        g2.drawString("LINES: " + gc.getStats().getLines(),  x, y);
        y += 70;
        g2.drawString("SCORE: " + gc.getStats().getScores(), x, y);

        drawBlocks(g2, gc.getCurrentMino().getBlocks());
        drawBlocks(g2, gc.getNextMino().getBlocks());

        for (Block b : gc.getStaticBlocks()) {
            drawSingleBlock(g2, b);
        }

        // Red flash on cleared rows (Controller counts, View only draws).
        if (gc.isEffectOn()) {
            g2.setColor(Color.red);
            for (int rowY : gc.getEffectY()) {
                g2.fillRect(f.getLeftX(), rowY, f.getWidth(), Block.SIZE);
            }
        }

        // Left-side title
        g2.setColor(Color.white);
        g2.setFont(new Font("Times New Roman", Font.ITALIC, 60));
        g2.drawString("Game Tetris", 55, f.getTopY() + 320);

        // Cover the area above the field so spawning Mino does not leak out.
        g2.setColor(Color.black);
        g2.fillRect(f.getLeftX() - 4, 0, f.getWidth() + 8, f.getTopY() - 4);

        // Redraw the top border line to keep a clean edge.
        g2.setColor(Color.white);
        g2.setStroke(new BasicStroke(4f));
        g2.drawLine(
            f.getLeftX()  - 4,
            f.getTopY()   - 4,
            f.getRightX() + 4,
            f.getTopY()   - 4
        );
    }

    private void drawBlocks(Graphics2D g2, Block[] blocks) {
        for (Block b : blocks) drawSingleBlock(g2, b);
    }

    private void drawSingleBlock(Graphics2D g2, Block b) {
        int margin = 2;
        g2.setColor(b.getColor());
        g2.fillRect(b.getX() + margin, b.getY() + margin,
                    Block.SIZE - 2 * margin, Block.SIZE - 2 * margin);
    }

    // ----- MENU / PAUSED overlay -----
    private void drawOverlayMenu(Graphics2D g2) {
        GameState state = gc.getGameState();

        if (state == GameState.PAUSED) {
            g2.setColor(new Color(0, 0, 0, 200));
            g2.fillRect(0, 0, GamePanel.WIDTH, GamePanel.HEIGHT);
        } else {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, GamePanel.WIDTH, GamePanel.HEIGHT);
        }

        g2.setColor(Color.white);
        g2.setFont(new Font("Arial", Font.BOLD, 60));

        String title = (state == GameState.PAUSED) ? "PAUSED" : "SIMPLE TETRIS";
        g2.drawString(title, GamePanel.WIDTH / 2 - 150, 200);
        // Menu options are rendered as JButtons by GamePanel.
    }

    // ----- HELP screen -----
    private void drawHelpScreen(Graphics2D g2) {
        if (gc.getPreHelp() == GameState.PAUSED) {
            g2.setColor(new Color(0, 0, 0, 200));
            g2.fillRect(0, 0, GamePanel.WIDTH, GamePanel.HEIGHT);
        } else {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, GamePanel.WIDTH, GamePanel.HEIGHT);
        }

        g2.setColor(Color.white);
        g2.setFont(new Font("Arial", Font.BOLD, 40));
        g2.drawString("HELP & RULES", 80, 80);

        g2.setFont(new Font("Arial", Font.BOLD, 24));
        g2.drawString("[PROJECT PURPOSE]", 80, 140);
        g2.setFont(new Font("Arial", Font.PLAIN, 18));
        g2.drawString("Apply OOP principles to build a structured, maintainable Tetris system.", 80, 170);
        g2.drawString("Focus on clean design, extensibility, and reusable game components.", 80, 195);

        g2.setFont(new Font("Arial", Font.BOLD, 24));
        g2.drawString("[RULES OF TETRIS]", 80, 240);
        g2.setFont(new Font("Arial", Font.PLAIN, 18));
        g2.drawString("Manipulate falling Tetrominoes to form complete horizontal lines.", 80, 270);
        g2.drawString("Completed lines are cleared and you earn points.", 80, 295);
        g2.drawString("The game ends when blocks reach the top of the board.", 80, 320);

        g2.setFont(new Font("Arial", Font.BOLD, 24));
        g2.drawString("[CONTROLS]", 80, 370);
        g2.setFont(new Font("Arial", Font.PLAIN, 18));
        g2.drawString("Left/Right or A/D : Move block horizontally", 80, 400);
        g2.drawString("Up or W           : Rotate block",             80, 425);
        g2.drawString("Down or S         : Soft drop",                80, 450);
        g2.drawString("Space             : Hard drop (drop instantly)", 80, 475);
        g2.drawString("P                 : Pause / Resume",           80, 500);
        g2.drawString("B                 : Back to Menu",             80, 525);
        // Back action is rendered as a JButton by GamePanel.
    }

    // ----- GAME OVER screen -----
    private void drawGameOverScreen(Graphics2D g2) {
        g2.setColor(new Color(0, 0, 0, 200));
        g2.fillRect(0, 0, GamePanel.WIDTH, GamePanel.HEIGHT);
        g2.setColor(Color.yellow);
        g2.setFont(new Font("Arial", Font.BOLD, 60));
        g2.drawString("GAME OVER", GamePanel.WIDTH / 2 - 150, 300);
        // New Game / Back actions are rendered as JButtons by GamePanel.
    }
}
