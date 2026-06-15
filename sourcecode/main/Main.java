package main;

import javax.swing.JFrame;
import controller.GameController;
import controller.GameEngine;
import controller.KeyHandler;
import view.GamePanel;

public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame("Simple Tetris");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);

        // 1. Input handler 
        KeyHandler keys = new KeyHandler();

        // 2. Controller, with input injected
        GameController controller = new GameController(keys);
        keys.setController(controller); // KeyHandler needs to read current gameState

        // 3. View, with controller and input injected
        GamePanel panel = new GamePanel(controller, keys);

        // 4. Game loop
        GameEngine engine = new GameEngine(controller, panel);

        window.add(panel);
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        engine.start();
    }
}
