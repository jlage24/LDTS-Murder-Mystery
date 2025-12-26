package com.t11g04.cluedo.model.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DifficultyTest {
    @Test
    void testEasyDifficulty() {
        assertEquals("Easy", Difficulty.EASY.getDisplayName());
        assertEquals(5, Difficulty.EASY.getCulpritCooldown());
    }

    @Test
    void testNormalDifficulty() {
        assertEquals("Normal", Difficulty.NORMAL.getDisplayName());
        assertEquals(3, Difficulty.NORMAL.getCulpritCooldown());
    }

    @Test
    void testHardDifficulty() {
        assertEquals("Hard", Difficulty.HARD.getDisplayName());
        assertEquals(1, Difficulty.HARD.getCulpritCooldown());
    }

    @Test
    void testCycleDifficulty() {
        assertEquals(Difficulty.NORMAL, Difficulty.EASY.next());
        assertEquals(Difficulty.HARD, Difficulty.NORMAL.next());
        assertEquals(Difficulty.EASY, Difficulty.HARD.next());
    }
}
