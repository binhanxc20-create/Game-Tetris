package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JButton;
import javax.swing.JPanel;
import controller.GameController;
import controller.KeyHandler;
import model.GameState;

// Hosts the KeyListener, on-screen menu buttons, and delegates painting to GameRenderer.
public class GamePanel extends JPanel {
    public static final int WIDTH  = GameController.WINDOW_WIDTH;
    public static final int HEIGHT = GameController.WINDOW_HEIGHT;

    private final GameController controller;
    private final KeyHandler keys;
    private final GameRenderer renderer;

    // Center menu buttons (shown in MENU / PAUSED / HELP / GAMEOVER).
    private final JButton btnResume  = makeButton("Resume Game (P)");
    private final JButton btnNewGame = makeButton("New Game (N)");
    private final JButton btnHelp    = makeButton("Help & Rules (H)");
    private final JButton btnQuit    = makeButton("Quit (Q)");
    private final JButton btnBack    = makeButton("Back (B)");

    // Side buttons (shown only while PLAYING).
    private final JButton btnPauseSide = makeSideButton("Pause (P)");
    private final JButton btnBackSide  = makeSideButton("Back to menu (B)");

    public GamePanel(GameController controller, KeyHandler keys) {
        this.controller = controller;
        this.keys = keys;
        this.renderer = new GameRenderer(controller);

        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.black);
        this.setLayout(null);
        this.addKeyListener(keys);
        this.setFocusable(true);

        wireButtons();
        addAllButtons();
    }

    private JButton makeButton(String label) {
        JButton b = new JButton(label);
        b.setFont(new Font("Arial", Font.PLAIN, 22));
        b.setFocusable(false); // do not steal keyboard focus from the game
        b.setVisible(false);
        return b;
    }

    private JButton makeSideButton(String label) {
        JButton b = new JButton(label);
        b.setFont(new Font("Arial", Font.PLAIN, 16));
        b.setFocusable(false);
        b.setVisible(false);
        return b;
    }

    // Each button forwards to KeyHandler.press*() so the existing
    // GameController.handleGlobalKeys logic stays untouched.
    private void wireButtons() {
        btnResume.addActionListener(e -> keys.pressPause()); // resume = pause toggle
        btnNewGame.addActionListener(e -> keys.pressNewGame());
        btnHelp.addActionListener(e -> keys.pressHelp());
        btnQuit.addActionListener(e -> keys.pressQuit());
        btnBack.addActionListener(e -> keys.pressBack());
        btnPauseSide.addActionListener(e -> keys.pressPause());
        btnBackSide.addActionListener(e -> keys.pressBack());
    }

    private void addAllButtons() {
        this.add(btnResume);
        this.add(btnNewGame);
        this.add(btnHelp);
        this.add(btnQuit);
        this.add(btnBack);
        this.add(btnPauseSide);
        this.add(btnBackSide);
    }

    // Show / hide / position buttons based on the current game state.
    private void updateButtonLayout() {
        GameState state = controller.getGameState();

        btnResume.setVisible(false);
        btnNewGame.setVisible(false);
        btnHelp.setVisible(false);
        btnQuit.setVisible(false);
        btnBack.setVisible(false);
        btnPauseSide.setVisible(false);
        btnBackSide.setVisible(false);

        int cx = WIDTH / 2 - 150;
        int bw = 300, bh = 40;

        if (state == GameState.MENU) {
            if (controller.existsCurrentPlaying()) {
                btnResume.setBounds(cx, 265, bw, bh);
                btnResume.setVisible(true);
            }
            btnNewGame.setBounds(cx, 325, bw, bh);
            btnHelp   .setBounds(cx, 385, bw, bh);
            btnQuit   .setBounds(cx, 445, bw, bh);
            btnNewGame.setVisible(true);
            btnHelp   .setVisible(true);
            btnQuit   .setVisible(true);
        } else if (state == GameState.PAUSED) {
            btnResume .setBounds(cx, 265, bw, bh);
            btnNewGame.setBounds(cx, 325, bw, bh);
            btnHelp   .setBounds(cx, 385, bw, bh);
            btnResume .setVisible(true);
            btnNewGame.setVisible(true);
            btnHelp   .setVisible(true);
        } else if (state == GameState.HELP) {
            btnBack.setBounds(80, 625, 150, bh);
            btnBack.setVisible(true);
        } else if (state == GameState.GAMEOVER) {
            btnNewGame.setBounds(cx, 375, bw, bh);
            btnBack   .setBounds(cx, 435, bw, bh);
            btnNewGame.setVisible(true);
            btnBack   .setVisible(true);
        } else if (state == GameState.PLAYING) {
            btnPauseSide.setBounds(40,  70, 140, 32);
            btnBackSide .setBounds(40, 115, 200, 32);
            btnPauseSide.setVisible(true);
            btnBackSide .setVisible(true);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        updateButtonLayout();
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        renderer.draw(g2);
    }
}
