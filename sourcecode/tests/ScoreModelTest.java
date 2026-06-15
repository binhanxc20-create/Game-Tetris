package tests;

import model.ScoreModel;

public class ScoreModelTest {
    public static void main(String[] args) {
        testScoringFormulaScalesWithLevel();
        testResetClearsAllFields();
        System.out.println("=== All tests passed ===");
    }

    static void testScoringFormulaScalesWithLevel() {
        int[] base = {40, 100, 300, 1200};
        for (int lines = 1; lines <= 4; lines++) {
            for (int level = 1; level <= 3; level++) {
                ScoreModel s = new ScoreModel();
                for (int i = 1; i < level; i++) s.levelUp();
                s.addScoreForLines(lines);

                int want = base[lines - 1] * level;
                if (s.getScores() != want) {
                    throw new AssertionError(
                        lines + " lines @ level " + level
                        + ": expected " + want + ", got " + s.getScores());
                }
            }
        }
        System.out.println("[PASS] scoring formula scales with level");
    }

    static void testResetClearsAllFields() {
        ScoreModel s = new ScoreModel();
        s.addLines(15);
        s.levelUp();
        s.addScoreForLines(3);
        s.decreaseDropInterval(20);

        s.reset();

        if (s.getScores()       != 0)  throw new AssertionError("scores not reset: " + s.getScores());
        if (s.getLevel()        != 1)  throw new AssertionError("level not reset: " + s.getLevel());
        if (s.getLines()        != 0)  throw new AssertionError("lines not reset: " + s.getLines());
        if (s.getDropInterval() != 60) throw new AssertionError("dropInterval not reset: " + s.getDropInterval());

        System.out.println("[PASS] reset clears all fields");
    }
}
