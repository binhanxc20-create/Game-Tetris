package controller;

import view.GamePanel;

public class GameEngine implements Runnable {
    private final int FPS = 60;
    private Thread gameThread;
    private GameController controller;
    private GamePanel panel;

    public GameEngine(GameController controller, GamePanel panel) {
        this.controller = controller;
        this.panel = panel;
    }

    public void start() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double drawInterval = 1e9 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        // The Game Loop
        while(gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if(delta >= 1) {
                controller.update(); // 1. Update logic (Controller)
                panel.repaint();     // 2. Request draw (View)
                delta--;
            }
        }
    }
}