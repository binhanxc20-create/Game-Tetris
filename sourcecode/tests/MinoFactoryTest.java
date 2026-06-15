package tests;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import controller.MinoFactory;
import model.GameField;

public class MinoFactoryTest {

    public static void main(String[] args) {
        MinoFactory factory = new MinoFactory(new GameField(0, 0), new ArrayList<>());

        Set<String> seen = new HashSet<>();
        for (int i = 0; i < 1000; i++) {
            seen.add(factory.pickMino().getClass().getSimpleName());
        }

        if (seen.size() != 7) {
            throw new AssertionError(
                "Factory only produces " + seen.size() + " of 7 expected Mino types: " + seen);
        }
        System.out.println("[PASS] factory produces all 7 Mino types");
    }
}