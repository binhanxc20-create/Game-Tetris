package controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import model.GameState;

// Keyboard listener. Stores one-shot flags read by GameController via consume*().
public class KeyHandler implements KeyListener {

    // Controller reference, only used to read the current game state.
    private GameController controller;

    private boolean upPressed, downPressed, leftPressed, rightPressed;
    private boolean pausePressed, instantlyDrop, helpPressed, backPressed, newGamePressed, quitPressed;

    public void setController(GameController controller) {
        this.controller = controller;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        // Mino control keys are only recorded while playing.
        if (controller != null && controller.getGameState() == GameState.PLAYING) {
            if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP)    upPressed     = true;
            if (code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT)  leftPressed   = true;
            if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN)  downPressed   = true;
            if (code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) rightPressed  = true;
            if (code == KeyEvent.VK_SPACE)                          instantlyDrop = true;
        }

        // State keys can be pressed on any screen.
        if (code == KeyEvent.VK_H) helpPressed    = true;
        if (code == KeyEvent.VK_B) backPressed    = true;
        if (code == KeyEvent.VK_N) newGamePressed = true;
        if (code == KeyEvent.VK_P) pausePressed   = true;
        if (code == KeyEvent.VK_Q) quitPressed    = true;
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}

    // consume*: read the flag and reset it to false (one-shot).
    public boolean consumeUp()       { boolean v = upPressed;      upPressed      = false; return v; }
    public boolean consumeDown()     { boolean v = downPressed;    downPressed    = false; return v; }
    public boolean consumeLeft()     { boolean v = leftPressed;    leftPressed    = false; return v; }
    public boolean consumeRight()    { boolean v = rightPressed;   rightPressed   = false; return v; }
    public boolean consumeHardDrop() { boolean v = instantlyDrop;  instantlyDrop  = false; return v; }
    public boolean consumePause()    { boolean v = pausePressed;   pausePressed   = false; return v; }
    public boolean consumeHelp()     { boolean v = helpPressed;    helpPressed    = false; return v; }
    public boolean consumeBack()     { boolean v = backPressed;    backPressed    = false; return v; }
    public boolean consumeNewGame()  { boolean v = newGamePressed; newGamePressed = false; return v; }
    public boolean consumeQuit()     { boolean v = quitPressed;    quitPressed    = false; return v; }

    // press*: programmatic triggers used by on-screen JButton actions.
    public void pressPause()   { pausePressed   = true; }
    public void pressHelp()    { helpPressed    = true; }
    public void pressBack()    { backPressed    = true; }
    public void pressNewGame() { newGamePressed = true; }
    public void pressQuit()    { quitPressed    = true; }
}
