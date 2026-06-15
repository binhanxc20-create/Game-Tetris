package model;

public class ScoreModel {
    private int level = 1;
    private int scores = 0;
    private int lines = 0;
    private int dropInterval = 60;

    public void reset() {
        this.level = 1;
        this.scores = 0;
        this.lines = 0;
        this.dropInterval = 60;
    }

    public int getLevel()        { return level; }
    public int getScores()       { return scores; }
    public int getLines()        { return lines; }
    public int getDropInterval() { return dropInterval; }

    public void addLines(int linesToAdd) { this.lines += linesToAdd; }
    public void levelUp()                { this.level++; }
    public void decreaseDropInterval(int amount) { this.dropInterval -= amount; }

    // Classic Tetris BPS scoring.
    public void addScoreForLines(int linesCleared) {
        switch (linesCleared) {
            case 1: scores += 40   * level; break;
            case 2: scores += 100  * level; break;
            case 3: scores += 300  * level; break;
            case 4: scores += 1200 * level; break;
            default: break;
        }
    }
}
