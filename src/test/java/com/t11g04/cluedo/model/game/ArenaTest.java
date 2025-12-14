package com.t11g04.cluedo.model.game;

import com.t11g04.cluedo.model.Position;
import com.t11g04.cluedo.model.game.elements.Wall;
import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ArenaTest {
    @Test
    void isEmpty() {
        Arena arena = new Arena(10, 10, Difficulty.NORMAL);
        arena.setWalls(Arrays.asList(new Wall(1, 1), new Wall(2, 2)));

        assertTrue(arena.isEmpty(new Position(0, 0))); // empty space
        assertFalse(arena.isEmpty(new Position(1, 1))); // wall
        assertFalse(arena.isEmpty(new Position(11, 11))); // out of bounds
        assertFalse(arena.isEmpty(new Position(-1, 0))); //out of bounds
    }
}
